package com.ibm.cobol.model;

/**
 * Response model for present value calculation.
 * Corresponds to COBVALU output.
 */
public class PresentValueResponse {
    
    private double presentValue;
    private String formattedValue;
    private String message;
    private boolean success;

    public PresentValueResponse() {
    }

    public PresentValueResponse(double presentValue, String formattedValue, String message, boolean success) {
        this.presentValue = presentValue;
        this.formattedValue = formattedValue;
        this.message = message;
        this.success = success;
    }

    public double getPresentValue() {
        return presentValue;
    }

    public void setPresentValue(double presentValue) {
        this.presentValue = presentValue;
    }

    public String getFormattedValue() {
        return formattedValue;
    }

    public void setFormattedValue(String formattedValue) {
        this.formattedValue = formattedValue;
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
