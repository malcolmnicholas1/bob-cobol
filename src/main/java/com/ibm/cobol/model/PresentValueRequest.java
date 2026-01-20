package com.ibm.cobol.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Request model for present value calculation.
 * Corresponds to COBVALU input parameters.
 */
public class PresentValueRequest {
    
    @NotNull(message = "Interest rate is required")
    @Min(value = 0, message = "Interest rate cannot be negative")
    private Double interestRate;
    
    @NotNull(message = "Cash flows are required")
    @Size(min = 1, max = 99, message = "Must provide between 1 and 99 cash flows")
    private double[] cashFlows;

    public PresentValueRequest() {
    }

    public PresentValueRequest(Double interestRate, double[] cashFlows) {
        this.interestRate = interestRate;
        this.cashFlows = cashFlows;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    public double[] getCashFlows() {
        return cashFlows;
    }

    public void setCashFlows(double[] cashFlows) {
        this.cashFlows = cashFlows;
    }
}

// Made with Bob
