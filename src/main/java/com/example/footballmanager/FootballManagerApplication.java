package com.example.footballmanager;

import com.example.footballmanager.service.EmailService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FootballManagerApplication {
    public static void main(String[] args) {
        SpringApplication.run(FootballManagerApplication.class, args);
    }
}