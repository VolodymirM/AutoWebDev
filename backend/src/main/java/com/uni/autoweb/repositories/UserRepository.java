package com.uni.autoweb.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uni.autoweb.dataentities.User;

public interface UserRepository extends JpaRepository<User, Long> {

    public User findByUsername(String username);

}
