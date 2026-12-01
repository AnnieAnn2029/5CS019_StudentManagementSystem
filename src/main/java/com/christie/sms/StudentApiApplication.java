package com.christie.sms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Launches the Spring Boot REST API server
@SpringBootApplication
public class StudentApiApplication {
    public static void main(String[] args) {
        // Ensures the MySQL database and tables exist before accepting requests
        DBConnector.initializeDatabase();
        SpringApplication.run(StudentApiApplication.class, args);
    }
}
