package com.uni.autoweb.services;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service; 

import com.uni.autoweb.dataentities.User;
import com.uni.autoweb.dataentities.UserPrincipal;
import com.uni.autoweb.repositories.UserRepository;

@Service 
public class MyUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public MyUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public org.springframework.security.core.userdetails.UserDetails loadUserByUsername(String username) throws org.springframework.security.core.userdetails.UsernameNotFoundException {
        User user = userRepository.findByUsername(username);

        if (user == null) {
            System.out.println("[WARN] User not found: " + username);
            throw new org.springframework.security.core.userdetails.UsernameNotFoundException("User not found: " + username);
        }

        return new UserPrincipal(user);
    }
}
