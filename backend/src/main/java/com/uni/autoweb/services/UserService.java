package com.uni.autoweb.services;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.uni.autoweb.dataentities.User;
import com.uni.autoweb.repositories.UserRepository;

@Service 
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder(10);

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User register(String username, String password) {
        String encodedPassword = bCryptPasswordEncoder.encode(password);
        User user = new User(username, encodedPassword);
        userRepository.save(user);
        return user;
    }
}
