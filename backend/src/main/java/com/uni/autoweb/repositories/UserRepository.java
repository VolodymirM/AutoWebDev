package com.uni.autoweb.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uni.autoweb.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    public User findByUsername(String username);
    public boolean existsByUsername(String username);
}
