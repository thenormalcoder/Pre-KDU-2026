package com.example.bookinventory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example.bookinventory")
public class BookinventoryappApplication {
    public static void main(String[] args) {
        SpringApplication.run(BookinventoryappApplication.class, args);
    }
}

