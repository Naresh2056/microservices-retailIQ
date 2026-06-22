package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ExceptionEventApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExceptionEventApplication.class, args);
    }

}
