package com.order.management.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/test")
    public String test() {
        return "Order Management API is Scaling and Running!";
    }

    @GetMapping("/welcome-test")
    public String welcome() {
        return "Spring Boot is successfully mapped and running!";
    }
}
