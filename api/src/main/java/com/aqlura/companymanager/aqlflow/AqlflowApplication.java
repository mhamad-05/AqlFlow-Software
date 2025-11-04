// Launches the AqlFlow backend service.
package com.aqlura.companymanager.aqlflow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AqlflowApplication {
    // Starts the Spring Boot application lifecycle.
    public static void main(String[] args) {
        SpringApplication.run(AqlflowApplication.class, args);
    }
}
