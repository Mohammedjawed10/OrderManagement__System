package com.order.management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@org.springframework.boot.autoconfigure.domain.EntityScan(basePackages = "com.order.management.entity")
@org.springframework.data.jpa.repository.config.EnableJpaRepositories(basePackages = "com.order.management.repository")
public class ManagementApplication implements org.springframework.boot.CommandLineRunner {

    public static void main(String[] args) {
        System.out.println("Starting Spring Boot Application inside Tomcat...");
        SpringApplication.run(ManagementApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=========================================");
        System.out.println("  ORDER MANAGEMENT SYSTEM IS NOW LIVE!   ");
        System.out.println("=========================================");
    }

}
