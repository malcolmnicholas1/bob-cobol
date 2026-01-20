package com.ibm.cobol.controller;

import com.ibm.cobol.model.LoanRequest;
import com.ibm.cobol.model.LoanResponse;
import com.ibm.cobol.model.PresentValueRequest;
import com.ibm.cobol.model.PresentValueResponse;
import com.ibm.cobol.service.LoanCalculatorService;
import com.ibm.cobol.service.PresentValueCalculatorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST API Controller for financial calculations.
 * Replicates COBCALC orchestration functionality.
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CalculatorController {

    private final LoanCalculatorService loanCalculatorService;
    private final PresentValueCalculatorService presentValueCalculatorService;

    @Autowired
    public CalculatorController(LoanCalculatorService loanCalculatorService,
                               PresentValueCalculatorService presentValueCalculatorService) {
        this.loanCalculatorService = loanCalculatorService;
        this.presentValueCalculatorService = presentValueCalculatorService;
    }

    /**
     * Calculate loan payment endpoint.
     * POST /api/loan
     * 
     * @param request Loan calculation request
     * @return Loan calculation response
     */
    @PostMapping("/loan")
    public ResponseEntity<LoanResponse> calculateLoan(@Valid @RequestBody LoanRequest request) {
        LoanResponse response = loanCalculatorService.calculateLoanPayment(request);
        
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    /**
     * Calculate present value endpoint.
     * POST /api/present-value
     * 
     * @param request Present value calculation request
     * @return Present value calculation response
     */
    @PostMapping("/present-value")
    public ResponseEntity<PresentValueResponse> calculatePresentValue(
            @Valid @RequestBody PresentValueRequest request) {
        PresentValueResponse response = presentValueCalculatorService.calculatePresentValue(request);
        
        if (response.isSuccess()) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    /**
     * Health check endpoint.
     * GET /api/health
     * 
     * @return Health status
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("CALC is running");
    }
}

// Made with Bob
