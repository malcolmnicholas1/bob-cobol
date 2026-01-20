package com.ibm.cobol.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * Request model for loan payment calculation.
 * Corresponds to COBLOAN input parameters.
 */
public class LoanRequest {
    
    @NotNull(message = "Loan amount is required")
    @Min(value = 1, message = "Loan amount must be positive")
    private Double loanAmount;
    
    @NotNull(message = "Annual interest rate is required")
    @Min(value = 0, message = "Interest rate cannot be negative")
    private Double annualInterestRate;
    
    @NotNull(message = "Number of months is required")
    @Min(value = 1, message = "Number of months must be at least 1")
    private Integer numberOfMonths;

    public LoanRequest() {
    }

    public LoanRequest(Double loanAmount, Double annualInterestRate, Integer numberOfMonths) {
        this.loanAmount = loanAmount;
        this.annualInterestRate = annualInterestRate;
        this.numberOfMonths = numberOfMonths;
    }

    public Double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(Double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public Double getAnnualInterestRate() {
        return annualInterestRate;
    }

    public void setAnnualInterestRate(Double annualInterestRate) {
        this.annualInterestRate = annualInterestRate;
    }

    public Integer getNumberOfMonths() {
        return numberOfMonths;
    }

    public void setNumberOfMonths(Integer numberOfMonths) {
        this.numberOfMonths = numberOfMonths;
    }
}

// Made with Bob
