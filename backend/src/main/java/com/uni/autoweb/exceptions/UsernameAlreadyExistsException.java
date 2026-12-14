package com.uni.autoweb.exceptions;

public class UsernameAlreadyExistsException extends RuntimeException {
    public UsernameAlreadyExistsException() {
        super("Username already exists");
    }

    public UsernameAlreadyExistsException(Throwable cause) {
        super("Username already exists", cause);
    }
}
