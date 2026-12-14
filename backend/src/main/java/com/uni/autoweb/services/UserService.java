package com.uni.autoweb.services;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.uni.autoweb.exceptions.InvalidCredentialsException;
import com.uni.autoweb.exceptions.UsernameAlreadyExistsException;
import com.uni.autoweb.model.User;
import com.uni.autoweb.repositories.UserRepository;

@Service 
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder(10);
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;

    public UserService(UserRepository userRepository, AuthenticationManager authenticationManager, JWTService jwtService) {
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public User register(String username, String password) {
        if (userRepository.existsByUsername(username))
            throw new UsernameAlreadyExistsException();
        String encodedPassword = bCryptPasswordEncoder.encode(password);
        User user = new User(username, encodedPassword);
        try {
            return userRepository.saveAndFlush(user);
        } catch (DataIntegrityViolationException exception) {
            if (userRepository.existsByUsername(username))
                throw new UsernameAlreadyExistsException(exception);
            throw exception;
        }
    }

    public String verify(String username, String password) {
        Authentication authentication;
        try {
            authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
            );
        } catch (AuthenticationException exception) {
            throw new InvalidCredentialsException(exception);
        }

        if (!authentication.isAuthenticated())
            throw new InvalidCredentialsException();

        return jwtService.generateToken(username);
    }
}
