package com.order.management;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PingController {

    @GetMapping("/ping-test")
    public String ping() {
        return "Spring Boot Context is UP and RUNNING!";
    }
}
