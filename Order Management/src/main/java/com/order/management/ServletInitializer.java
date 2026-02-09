package com.order.management;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

public class ServletInitializer extends SpringBootServletInitializer {

    public ServletInitializer() {
        System.out.println("!!! ServletInitializer is being initialized by Tomcat !!!");
    }

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        System.out.println(">>> Spring Boot is starting inside Tomcat context...");
        return application.sources(ManagementApplication.class);
    }

}
