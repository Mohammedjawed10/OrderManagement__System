package com.order.management;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        // This tells Spring to serve the index.html from the webapp folder
        return "forward:/index.html";
    }
}
