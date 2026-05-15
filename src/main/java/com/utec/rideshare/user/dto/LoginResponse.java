package com.utec.rideshare.user.dto;

public record LoginResponse(String token, long expiresIn) {
}
