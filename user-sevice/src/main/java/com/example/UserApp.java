package com.example;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableFeignClients
public class UserApp {
    public static void main(String[] args) {

        SpringApplication.run(UserApp.class,args);
    }
}
