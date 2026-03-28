package com.patient.management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan
 *
 * This is the ENTRY POINT of our Spring Boot application.
 * Think of it like the main() function in a C program.
 *
 * Tanglish: Indha class dhan namma application-oda starting point.
 * SpringApplication.run() call pannumbodhu, Spring Boot full-ah start aagum.
 */
@SpringBootApplication
public class PatientManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(PatientManagementApplication.class, args);
        System.out.println("✅ Patient Management System is running on port 8080!");
    }
}
