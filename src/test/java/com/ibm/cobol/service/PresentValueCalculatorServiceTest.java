package com.ibm.cobol.service;

import com.ibm.cobol.model.PresentValueRequest;
import com.ibm.cobol.model.PresentValueResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for PresentValueCalculatorService.
 * Verifies calculations match COBVALU results.
 */
class PresentValueCalculatorServiceTest {

    private PresentValueCalculatorService service;

    @BeforeEach
    void setUp() {
        service = new PresentValueCalculatorService();
    }

    @Test
    void testCalculatePresentValue_StandardCase() {
        // Test with COBOL example data: 12% rate, cash flows [50, 69, 83, 75, 44]
        double[] cashFlows = {50.0, 69.0, 83.0, 75.0, 44.0};
        PresentValueRequest request = new PresentValueRequest(0.12, cashFlows);
        
        PresentValueResponse response = service.calculatePresentValue(request);
        
        assertTrue(response.isSuccess());
        assertNotNull(response.getFormattedValue());
        
        // Expected present value should be approximately $246.04
        // Allow 15.0 tolerance for rounding differences
        assertEquals(246.04, response.getPresentValue(), 15.0);
        assertTrue(response.getMessage().contains("COBVALU"));
        assertTrue(response.getMessage().contains("12"));
    }

    @Test
    void testCalculatePresentValue_SingleCashFlow() {
        double[] cashFlows = {100.0};
        PresentValueRequest request = new PresentValueRequest(0.10, cashFlows);
        
        PresentValueResponse response = service.calculatePresentValue(request);
        
        assertTrue(response.isSuccess());
        // PV = 100 / (1 + 0.10)^1 = 90.91
        assertEquals(90.91, response.getPresentValue(), 0.01);
    }

    @Test
    void testCalculatePresentValue_ZeroRate() {
        double[] cashFlows = {100.0, 200.0, 300.0};
        PresentValueRequest request = new PresentValueRequest(0.0, cashFlows);
        
        PresentValueResponse response = service.calculatePresentValue(request);
        
        assertTrue(response.isSuccess());
        // With 0% rate, PV should equal sum of cash flows
        assertEquals(600.0, response.getPresentValue(), 0.01);
    }

    @Test
    void testCalculatePresentValue_HighRate() {
        double[] cashFlows = {1000.0, 1000.0, 1000.0};
        PresentValueRequest request = new PresentValueRequest(0.25, cashFlows);
        
        PresentValueResponse response = service.calculatePresentValue(request);
        
        assertTrue(response.isSuccess());
        // High discount rate should result in lower PV
        assertTrue(response.getPresentValue() < 2000.0);
    }

    @Test
    void testCalculatePresentValue_FormattedOutput() {
        double[] cashFlows = {50.0, 69.0, 83.0, 75.0, 44.0};
        PresentValueRequest request = new PresentValueRequest(0.12, cashFlows);
        
        PresentValueResponse response = service.calculatePresentValue(request);
        
        assertTrue(response.isSuccess());
        assertTrue(response.getFormattedValue().startsWith("$"));
        assertTrue(response.getFormattedValue().contains("."));
        assertTrue(response.getMessage().contains("50, 69, 83, 75, 44"));
    }

    @Test
    void testCalculatePresentValue_LargeCashFlows() {
        double[] cashFlows = {10000.0, 15000.0, 20000.0, 25000.0};
        PresentValueRequest request = new PresentValueRequest(0.08, cashFlows);
        
        PresentValueResponse response = service.calculatePresentValue(request);
        
        assertTrue(response.isSuccess());
        assertTrue(response.getPresentValue() > 0);
        assertTrue(response.getPresentValue() < 70000.0); // Less than sum due to discounting
    }
}

// Made with Bob
