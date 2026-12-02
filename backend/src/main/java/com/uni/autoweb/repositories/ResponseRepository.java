package com.uni.autoweb.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uni.autoweb.dataentities.Response;

public interface ResponseRepository extends JpaRepository<Response, Long> {

    List<Response> findByUserIdOrderByMessageIdAsc(Long userId);

}
