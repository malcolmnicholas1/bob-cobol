package com.ibm.cobol.util;

/**
 * Financial calculation utility class.
 * Implements financial formulas equivalent to COBOL intrinsic functions.
 */
public class FinancialCalculator {

    /**
     * Calculate the annuity factor for loan payment calculations.
     * Equivalent to COBOL FUNCTION ANNUITY.
     * 
     * Formula: r * (1 + r)^n / ((1 + r)^n - 1)
     * 
     * @param periodicRate The interest rate per period (e.g., monthly rate)
     * @param numberOfPeriods The total number of payment periods
     * @return The annuity factor
     */
    public static double calculateAnnuity(double periodicRate, int numberOfPeriods) {
        if (periodicRate == 0) {
            return 1.0 / numberOfPeriods;
        }
        
        double onePlusRate = 1.0 + periodicRate;
        double powerTerm = Math.pow(onePlusRate, numberOfPeriods);
        
        return periodicRate * powerTerm / (powerTerm - 1.0);
    }

    /**
     * Calculate the monthly payment for a loan.
     * 
     * @param loanAmount The principal loan amount
     * @param annualInterestRate The annual interest rate (as decimal, e.g., 0.09 for 9%)
     * @param numberOfMonths The loan term in months
     * @return The monthly payment amount
     */
    public static double calculateLoanPayment(double loanAmount, double annualInterestRate, 
                                             int numberOfMonths) {
        double monthlyRate = annualInterestRate / 12.0;
        double annuityFactor = calculateAnnuity(monthlyRate, numberOfMonths);
        return loanAmount * annuityFactor;
    }

    /**
     * Calculate the present value of a series of cash flows.
     * Equivalent to COBOL FUNCTION PRESENT-VALUE.
     * 
     * Formula: PV = Σ(CF_i / (1 + r)^i) for i = 1 to n
     * 
     * @param discountRate The discount rate per period (as decimal)
     * @param cashFlows Array of cash flows for each period
     * @return The present value
     */
    public static double calculatePresentValue(double discountRate, double[] cashFlows) {
        double presentValue = 0.0;
        
        for (int i = 0; i < cashFlows.length; i++) {
            int period = i + 1; // Periods start at 1
            double discountFactor = Math.pow(1.0 + discountRate, period);
            presentValue += cashFlows[i] / discountFactor;
        }
        
        return presentValue;
    }

    /**
     * Format a currency value to match COBOL output format.
     * Pattern: $$$$,$$$,$$9.99
     * 
     * @param value The numeric value to format
     * @return Formatted currency string
     */
    public static String formatCurrency(double value) {
        return String.format("$%,.2f", value);
    }
}

// Made with Bob
