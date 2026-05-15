package com.utec.rideshare.user.dto;

import com.utec.rideshare.user.domain.User;

public record UserResponse(Long id, String username, String email) {
    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getUsername(), user.getEmail());
    }
}
