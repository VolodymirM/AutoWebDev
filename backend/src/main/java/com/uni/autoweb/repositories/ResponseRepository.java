package com.uni.autoweb.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uni.autoweb.dataentities.Response;

public interface ResponseRepository extends JpaRepository<Response, Long> {

}
