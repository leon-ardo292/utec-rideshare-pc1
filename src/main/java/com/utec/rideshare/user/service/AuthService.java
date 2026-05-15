package com.utec.rideshare.user.service;

import com.utec.rideshare.exception.InvalidCredentialsException;
import com.utec.rideshare.exception.InvalidEmailDomainException;
import com.utec.rideshare.exception.UserAlreadyExistsException;
import com.utec.rideshare.security.JwtService;
import com.utec.rideshare.user.domain.User;
import com.utec.rideshare.user.dto.LoginRequest;
import com.utec.rideshare.user.dto.LoginResponse;
import com.utec.rideshare.user.dto.RegisterRequest;
import com.utec.rideshare.user.dto.UserResponse;
import com.utec.rideshare.user.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final ModelMapper modelMapper;
    private final AuthenticationManager authenticationManager;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            ModelMapper modelMapper,
            AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.modelMapper = modelMapper;
        this.authenticationManager = authenticationManager;
    }

    public UserResponse register(RegisterRequest request) {
        if (!request.email().endsWith("@utec.edu.pe")) {
            throw new InvalidEmailDomainException("Email must end with @utec.edu.pe");
        }
        if (userRepository.existsByUsernameOrEmail(request.username(), request.email())) {
            throw new UserAlreadyExistsException("Username or email is already registered");
        }
        User user = new User(request.username(), request.email(), passwordEncoder.encode(request.password()));
        return modelMapper.map(userRepository.save(user), UserResponse.class);
    }

    public LoginResponse login(LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        } catch (BadCredentialsException exception) {
            throw new InvalidCredentialsException("Invalid username or password");
        }
        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid username or password"));
        return new LoginResponse(jwtService.generateToken(user), jwtService.getExpirationSeconds());
    }
}
