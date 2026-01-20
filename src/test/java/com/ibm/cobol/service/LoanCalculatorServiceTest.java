package com.ibm.cobol.service;

import com.ibm.cobol.model.LoanRequest;
import com.ibm.cobol.model.LoanResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for LoanCalculatorService.
 * Verifies calculations match COBLOAN results.
 */
class LoanCalculatorServiceTest {

    private LoanCalculatorService service;

    @BeforeEach
    void setUp() {
        service = new LoanCalculatorService();
    }

    @Test
    void testCalculateLoanPayment_StandardCase() {
        // Test with COBOL example data: $30,000 at 9% for 24 months
        LoanRequest request = new LoanRequest(30000.0, 0.09, 24);
        
        LoanResponse response = service.calculateLoanPayment(request);
        
        assertTrue(response.isSuccess());
        assertNotNull(response.getFormattedPayment());
        
        // Expected payment should be approximately $1,371.53
        // Allow 1.0 tolerance for rounding differences
        assertEquals(1371.53, response.getMonthlyPayment(), 1.0);
        assertTrue(response.getMessage().contains("COBLOAN"));
        assertTrue(response.getMessage().contains("24 month"));
    }

    @Test
    void testCalculateLoanPayment_DifferentAmount() {
        LoanRequest request = new LoanRequest(50000.0, 0.05, 36);
        
        LoanResponse response = service.calculateLoanPayment(request);
        
        assertTrue(response.isSuccess());
        assertTrue(response.getMonthlyPayment() > 0);
        assertNotNull(response.getFormattedPayment());
    }

    @Test
    void testCalculateLoanPayment_ZeroInterest() {
        LoanRequest request = new LoanRequest(12000.0, 0.0, 12);
        
        LoanResponse response = service.calculateLoanPayment(request);
        
        assertTrue(response.isSuccess());
        // With 0% interest, payment should be principal / months
        assertEquals(1000.0, response.getMonthlyPayment(), 0.01);
    }

    @Test
    void testCalculateLoanPayment_HighInterest() {
        LoanRequest request = new LoanRequest(10000.0, 0.20, 12);
        
        LoanResponse response = service.calculateLoanPayment(request);
        
        assertTrue(response.isSuccess());
        assertTrue(response.getMonthlyPayment() > 833.33); // More than simple division
    }

    @Test
    void testCalculateLoanPayment_FormattedOutput() {
        LoanRequest request = new LoanRequest(30000.0, 0.09, 24);
        
        LoanResponse response = service.calculateLoanPayment(request);
        
        assertTrue(response.isSuccess());
        assertTrue(response.getFormattedPayment().startsWith("$"));
        assertTrue(response.getFormattedPayment().contains(","));
        assertTrue(response.getFormattedPayment().contains("."));
    }
}

// Made with Bob
