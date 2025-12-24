package com.vendor.rules;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

/**
 * Main Spring Boot Application class for Vendor Rules Engine.
 * This application provides a configurable business rules system
 * for vendor classification based on questionnaire responses.
 */
@SpringBootApplication
@EnableMongoRepositories
public class VendorRulesApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(VendorRulesApplication.class, args);
    }
}
