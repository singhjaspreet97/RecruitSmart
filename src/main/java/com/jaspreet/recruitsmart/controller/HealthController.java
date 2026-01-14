package com.jaspreet.recruitsmart.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/test")
    public String test() {
        return "test works";
    }

    @GetMapping("/health")
    public String health() {
        return "RecruitSmart backend is running 🚀";
    }
}