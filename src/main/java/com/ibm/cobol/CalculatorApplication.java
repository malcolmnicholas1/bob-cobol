package com.ibm.cobol;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot application class.
 * COBOL Financial Calculator Web Application.
 * 
 * Replicates functionality from COBOL programs:
 * - COBCALC: Main orchestration
 * - COBLOAN: Loan payment calculation
 * - COBVALU: Present value calculation
 */
@SpringBootApplication
public class CalculatorApplication {

    public static void main(String[] args) {
        System.out.println("CALC Begins.");
        SpringApplication.run(CalculatorApplication.class, args);
        System.out.println("CALC is ready at http://localhost:8080");
    }
}

// Made with Bob
