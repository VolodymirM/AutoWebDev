package com.uni.autoweb.services;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;

import com.uni.autoweb.exceptions.UsernameAlreadyExistsException;
import com.uni.autoweb.model.User;
import com.uni.autoweb.repositories.UserRepository;

class UserServiceTest {
    private final UserRepository userRepository = mock(UserRepository.class);
    private final UserService userService = new UserService(
            userRepository, mock(AuthenticationManager.class), mock(JWTService.class));

    @Test
    void registerRejectsAnExistingUsernameBeforeSaving() {
        when(userRepository.existsByUsername("existing")).thenReturn(true);

        assertThrows(UsernameAlreadyExistsException.class,
                () -> userService.register("existing", "password"));

        verify(userRepository, never()).saveAndFlush(any(User.class));
    }

    @Test
    void registerRejectsUsernameWhenUniqueConstraintIsViolated() {
        when(userRepository.existsByUsername("racing-request")).thenReturn(false, true);
        when(userRepository.saveAndFlush(any(User.class)))
                .thenThrow(new DataIntegrityViolationException("duplicate username"));

        assertThrows(UsernameAlreadyExistsException.class,
                () -> userService.register("racing-request", "password"));
    }
}
