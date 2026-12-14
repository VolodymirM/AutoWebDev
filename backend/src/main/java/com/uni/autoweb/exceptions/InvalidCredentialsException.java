package com.uni.autoweb.exceptions;

public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException() {
        super("Invalid username or password");
    }

    public InvalidCredentialsException(Throwable cause) {
        super("Invalid username or password", cause);
    }
}
