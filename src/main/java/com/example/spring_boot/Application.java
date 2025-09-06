package com.example.spring_boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com/example/spring_boot/controller", "com/example/spring_boot/service", "com/example/spring_boot/model"})
class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
