package com.ibm.cobol.model;

/**
 * Response model for loan payment calculation.
 * Corresponds to COBLOAN output.
 */
public class LoanResponse {
    
    private double monthlyPayment;
    private String formattedPayment;
    private String message;
    private boolean success;

    public LoanResponse() {
    }

    public LoanResponse(double monthlyPayment, String formattedPayment, String message, boolean success) {
        this.monthlyPayment = monthlyPayment;
        this.formattedPayment = formattedPayment;
        this.message = message;
        this.success = success;
    }

    public double getMonthlyPayment() {
        return monthlyPayment;
    }

    public void setMonthlyPayment(double monthlyPayment) {
        this.monthlyPayment = monthlyPayment;
    }

    public String getFormattedPayment() {
        return formattedPayment;
    }

    public void setFormattedPayment(String formattedPayment) {
        this.formattedPayment = formattedPayment;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}

// Made with Bob
