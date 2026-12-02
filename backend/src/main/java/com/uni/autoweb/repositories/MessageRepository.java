package com.uni.autoweb.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uni.autoweb.dataentities.Message;

public interface MessageRepository extends JpaRepository<Message, Long> {

    List<Message> findByUserIdOrderByCreatedAtAsc(Long userId);
}
