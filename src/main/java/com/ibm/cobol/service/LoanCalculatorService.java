package com.ibm.cobol.service;

import com.ibm.cobol.model.LoanRequest;
import com.ibm.cobol.model.LoanResponse;
import com.ibm.cobol.util.FinancialCalculator;
import org.springframework.stereotype.Service;

/**
 * Service class for loan payment calculations.
 * Replicates COBLOAN functionality.
 */
@Service
public class LoanCalculatorService {

    /**
     * Calculate monthly loan payment.
     * Replicates COBLOAN logic:
     * - Input: loan amount, annual interest rate, number of months
     * - Calculation: payment = loanAmount * ANNUITY(monthlyRate, periods)
     * - Output: formatted message with payment amount
     * 
     * @param request Loan calculation request
     * @return Loan calculation response
     */
    public LoanResponse calculateLoanPayment(LoanRequest request) {
        try {
            // Extract input values
            double loanAmount = request.getLoanAmount();
            double annualInterestRate = request.getAnnualInterestRate();
            int numberOfMonths = request.getNumberOfMonths();
            
            // Calculate monthly payment using annuity formula
            double monthlyPayment = FinancialCalculator.calculateLoanPayment(
                loanAmount, annualInterestRate, numberOfMonths
            );
            
            // Format the payment amount
            String formattedPayment = FinancialCalculator.formatCurrency(monthlyPayment);
            
            // Build message matching COBLOAN output format
            String message = String.format(
                "COBLOAN: Repayment amount for a %d month loan of %s at %.1f%% interest is: %s",
                numberOfMonths,
                FinancialCalculator.formatCurrency(loanAmount),
                annualInterestRate * 100,
                formattedPayment
            );
            
            return new LoanResponse(monthlyPayment, formattedPayment, message, true);
            
        } catch (Exception e) {
            return new LoanResponse(0, "$0.00", 
                "Error calculating loan payment: " + e.getMessage(), false);
        }
    }
}

// Made with Bob
