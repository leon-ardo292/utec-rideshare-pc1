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
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public UserResponse register(RegisterRequest request) {
        if (!request.email().endsWith("@utec.edu.pe")) {
            throw new InvalidEmailDomainException("Email must end with @utec.edu.pe");
        }
        if (userRepository.existsByUsernameOrEmail(request.username(), request.email())) {
            throw new UserAlreadyExistsException("Username or email is already registered");
        }
        User user = new User(request.username(), request.email(), passwordEncoder.encode(request.password()));
        return UserResponse.from(userRepository.save(user));
    }

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.username())
                .filter(found -> passwordEncoder.matches(request.password(), found.getPassword()))
                .orElseThrow(() -> new InvalidCredentialsException("Invalid username or password"));
        return new LoginResponse(jwtService.generateToken(user), jwtService.getExpirationSeconds());
    }
}
