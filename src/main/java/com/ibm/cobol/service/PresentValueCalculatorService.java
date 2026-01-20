package com.ibm.cobol.service;

import com.ibm.cobol.model.PresentValueRequest;
import com.ibm.cobol.model.PresentValueResponse;
import com.ibm.cobol.util.FinancialCalculator;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;
import java.util.stream.DoubleStream;

/**
 * Service class for present value calculations.
 * Replicates COBVALU functionality.
 */
@Service
public class PresentValueCalculatorService {

    /**
     * Calculate present value of cash flows.
     * Replicates COBVALU logic:
     * - Input: interest rate, array of cash flows
     * - Calculation: PV = PRESENT-VALUE(rate, cashFlows)
     * - Output: formatted message with present value
     * 
     * @param request Present value calculation request
     * @return Present value calculation response
     */
    public PresentValueResponse calculatePresentValue(PresentValueRequest request) {
        try {
            // Extract input values
            double interestRate = request.getInterestRate();
            double[] cashFlows = request.getCashFlows();
            
            // Calculate present value
            double presentValue = FinancialCalculator.calculatePresentValue(
                interestRate, cashFlows
            );
            
            // Format the present value
            String formattedValue = FinancialCalculator.formatCurrency(presentValue);
            
            // Format cash flows for display (matching COBVALU output)
            String cashFlowsStr = DoubleStream.of(cashFlows)
                .mapToObj(cf -> String.format("%.0f", cf))
                .collect(Collectors.joining(", "));
            
            // Build message matching COBVALU output format
            String message = String.format(
                "COBVALU: Present value for rate of %.2f%% given amounts %s is: %s",
                interestRate * 100,
                cashFlowsStr,
                formattedValue
            );
            
            return new PresentValueResponse(presentValue, formattedValue, message, true);
            
        } catch (Exception e) {
            return new PresentValueResponse(0, "$0.00", 
                "Error calculating present value: " + e.getMessage(), false);
        }
    }
}

// Made with Bob
