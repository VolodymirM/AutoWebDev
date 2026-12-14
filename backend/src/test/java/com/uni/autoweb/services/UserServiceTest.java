package com.uni.autoweb.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import com.uni.autoweb.exceptions.InvalidCredentialsException;
import com.uni.autoweb.exceptions.UsernameAlreadyExistsException;
import com.uni.autoweb.model.User;
import com.uni.autoweb.repositories.UserRepository;

class UserServiceTest {
    private final UserRepository userRepository = mock(UserRepository.class);
    private final AuthenticationManager authenticationManager = mock(AuthenticationManager.class);
    private final JWTService jwtService = mock(JWTService.class);
    private final UserService userService = new UserService(
            userRepository, authenticationManager, jwtService);

    @Test
    void registerRejectsAnExistingUsernameBeforeSaving() {
        when(userRepository.existsByUsername("existing")).thenReturn(true);

        UsernameAlreadyExistsException exception = assertThrows(UsernameAlreadyExistsException.class,
                () -> userService.register("existing", "password"));

        assertEquals("Username already exists", exception.getMessage());
        verify(userRepository, never()).saveAndFlush(any(User.class));
    }

    @Test
    void registerRejectsUsernameWhenUniqueConstraintIsViolated() {
        when(userRepository.existsByUsername("racing-request")).thenReturn(false, true);
        when(userRepository.saveAndFlush(any(User.class)))
                .thenThrow(new DataIntegrityViolationException("duplicate username"));

        UsernameAlreadyExistsException exception = assertThrows(UsernameAlreadyExistsException.class,
                () -> userService.register("racing-request", "password"));

        assertEquals("Username already exists", exception.getMessage());
    }

    @Test
    void verifyRejectsInvalidCredentials() {
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenThrow(new BadCredentialsException("Bad credentials"));

        InvalidCredentialsException exception = assertThrows(InvalidCredentialsException.class,
                () -> userService.verify("user", "wrong-password"));

        assertEquals("Invalid username or password", exception.getMessage());
        verify(jwtService, never()).generateToken(anyString());
    }

    @Test
    void verifyRejectsUnauthenticatedResult() {
        Authentication authentication = mock(Authentication.class);
        when(authentication.isAuthenticated()).thenReturn(false);
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(authentication);

        assertThrows(InvalidCredentialsException.class,
                () -> userService.verify("user", "password"));
        verify(jwtService, never()).generateToken(anyString());
    }
}
