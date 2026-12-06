package com.uni.autoweb.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class JWTServiceTest {

    private final JWTService jwtService = new JWTService();
    private final String username = "testusername";

    @Test
    void testExtractUsername() {
        System.out.println("Testing extractUsername with username: " + username);
        String token = jwtService.generateToken(username);
        String extractedUsername = jwtService.extractUsername(token);
        System.out.println("Generated token: " + token);
        System.out.println("Extracted username: " + extractedUsername);
        assertEquals(username, extractedUsername);
    }
    
    @Test
    void testValidateToken() {
        System.out.println("Testing validateToken with username: " + username);
        String token = jwtService.generateToken(username);
        System.out.println("Generated token: " + token);
        System.out.println("Validating token for username: " + username);
        assertTrue(jwtService.validateToken(token, new org.springframework.security.core.userdetails.User(username, "", new java.util.ArrayList<>())));
    }

}
