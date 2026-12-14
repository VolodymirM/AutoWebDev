package com.uni.autoweb.controllers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.uni.autoweb.exceptions.UsernameAlreadyExistsException;

class ApiExceptionHandlerTest {
    @Test
    void usernameConflictReturnsConflictStatusAndMessage() {
        ApiExceptionHandler handler = new ApiExceptionHandler();

        ResponseEntity<Map<String, String>> response =
                handler.handleUsernameAlreadyExists(new UsernameAlreadyExistsException());

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertEquals("Username already exists", response.getBody().get("message"));
    }
}
