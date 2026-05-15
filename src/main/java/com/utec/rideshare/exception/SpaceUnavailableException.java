package com.utec.rideshare.exception;

public class SpaceUnavailableException extends RuntimeException {
    public SpaceUnavailableException(String message) {
        super(message);
    }
}
