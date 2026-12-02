package com.uni.autoweb.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uni.autoweb.dataentities.Response;
import com.uni.autoweb.services.ResponseService;

@RestController 
@RequestMapping("/responses/{userId}")
public class ResponseController {

    private final ResponseService responseService;

    public ResponseController(ResponseService responseService) {
        this.responseService = responseService;
    }

    @GetMapping()
    public List<Response> getResponsesByUserId(@PathVariable Long userId) {
        return responseService.getResponsesByUserId(userId);
    }
}