// COBOL Financial Calculator - JavaScript Client
// Handles form submissions, API calls, and UI updates

const API_BASE_URL = 'http://localhost:8080/api';

// Initialize on page load
document.addEventListener('DOMContentLoaded', function() {
    console.log('CALC Begins.');
    
    // Set up form event listeners
    document.getElementById('loanForm').addEventListener('submit', handleLoanSubmit);
    document.getElementById('presentValueForm').addEventListener('submit', handlePVSubmit);
    
    // Initialize with one cash flow input
    initializeCashFlows();
});

// ==================== Loan Calculator ====================

async function handleLoanSubmit(event) {
    event.preventDefault();
    
    // Clear previous errors
    clearErrors();
    
    // Get form values
    const loanAmount = parseFloat(document.getElementById('loanAmount').value);
    const annualInterestRate = parseFloat(document.getElementById('annualInterestRate').value) / 100;
    const numberOfMonths = parseInt(document.getElementById('numberOfMonths').value);
    
    // Validate inputs
    if (!validateLoanInputs(loanAmount, annualInterestRate, numberOfMonths)) {
        return;
    }
    
    // Prepare request
    const request = {
        loanAmount: loanAmount,
        annualInterestRate: annualInterestRate,
        numberOfMonths: numberOfMonths
    };
    
    // Show loading state
    const submitButton = event.target.querySelector('button[type="submit"]');
    const originalText = submitButton.textContent;
    submitButton.textContent = 'Calculating...';
    submitButton.disabled = true;
    
    try {
        // Call API
        const response = await fetch(`${API_BASE_URL}/loan`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(request)
        });
        
        const result = await response.json();
        
        if (response.ok && result.success) {
            displayLoanResult(result);
        } else {
            displayError('loanResult', result.message || 'Error calculating loan payment');
        }
    } catch (error) {
        displayError('loanResult', 'Network error: Unable to connect to server');
        console.error('Error:', error);
    } finally {
        // Reset button
        submitButton.textContent = originalText;
        submitButton.disabled = false;
    }
}

function validateLoanInputs(amount, rate, months) {
    let isValid = true;
    
    if (amount <= 0) {
        showError('loanAmountError', 'Loan amount must be positive');
        isValid = false;
    }
    
    if (rate < 0 || rate > 1) {
        showError('interestRateError', 'Interest rate must be between 0 and 100');
        isValid = false;
    }
    
    if (months < 1 || months > 600) {
        showError('monthsError', 'Number of months must be between 1 and 600');
        isValid = false;
    }
    
    return isValid;
}

function displayLoanResult(result) {
    const resultBox = document.getElementById('loanResult');
    const resultContent = document.getElementById('loanResultContent');
    
    resultContent.innerHTML = `
        <div class="result-value">Monthly Payment: ${result.formattedPayment}</div>
        <div class="result-message">${result.message}</div>
    `;
    
    resultBox.style.display = 'block';
    resultBox.scrollIntoView({ behavior: 'smooth', block: 'nearest' });
}

// ==================== Present Value Calculator ====================

async function handlePVSubmit(event) {
    event.preventDefault();
    
    // Clear previous errors
    clearErrors();
    
    // Get form values
    const discountRate = parseFloat(document.getElementById('discountRate').value) / 100;
    const cashFlowInputs = document.querySelectorAll('.cash-flow');
    const cashFlows = Array.from(cashFlowInputs).map(input => parseFloat(input.value));
    
    // Validate inputs
    if (!validatePVInputs(discountRate, cashFlows)) {
        return;
    }
    
    // Prepare request
    const request = {
        interestRate: discountRate,
        cashFlows: cashFlows
    };
    
    // Show loading state
    const submitButton = event.target.querySelector('button[type="submit"]');
    const originalText = submitButton.textContent;
    submitButton.textContent = 'Calculating...';
    submitButton.disabled = true;
    
    try {
        // Call API
        const response = await fetch(`${API_BASE_URL}/present-value`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(request)
        });
        
        const result = await response.json();
        
        if (response.ok && result.success) {
            displayPVResult(result);
        } else {
            displayError('pvResult', result.message || 'Error calculating present value');
        }
    } catch (error) {
        displayError('pvResult', 'Network error: Unable to connect to server');
        console.error('Error:', error);
    } finally {
        // Reset button
        submitButton.textContent = originalText;
        submitButton.disabled = false;
    }
}

function validatePVInputs(rate, cashFlows) {
    let isValid = true;
    
    if (rate < 0 || rate > 1) {
        showError('discountRateError', 'Discount rate must be between 0 and 100');
        isValid = false;
    }
    
    if (cashFlows.length === 0) {
        showError('cashFlowsError', 'At least one cash flow is required');
        isValid = false;
    }
    
    if (cashFlows.some(cf => isNaN(cf))) {
        showError('cashFlowsError', 'All cash flows must be valid numbers');
        isValid = false;
    }
    
    return isValid;
}

function displayPVResult(result) {
    const resultBox = document.getElementById('pvResult');
    const resultContent = document.getElementById('pvResultContent');
    
    resultContent.innerHTML = `
        <div class="result-value">Present Value: ${result.formattedValue}</div>
        <div class="result-message">${result.message}</div>
    `;
    
    resultBox.style.display = 'block';
    resultBox.scrollIntoView({ behavior: 'smooth', block: 'nearest' });
}

// ==================== Cash Flow Management ====================

function initializeCashFlows() {
    const container = document.getElementById('cashFlowsContainer');
    container.innerHTML = '';
    for (let i = 0; i < 5; i++) {
        addCashFlowInput(i + 1);
    }
}

function addCashFlow() {
    const container = document.getElementById('cashFlowsContainer');
    const currentCount = container.children.length;
    
    if (currentCount >= 99) {
        showError('cashFlowsError', 'Maximum 99 cash flows allowed');
        return;
    }
    
    addCashFlowInput(currentCount + 1);
}

function addCashFlowInput(periodNumber) {
    const container = document.getElementById('cashFlowsContainer');
    const div = document.createElement('div');
    div.className = 'cash-flow-input';
    div.innerHTML = `
        <input type="number" class="cash-flow" placeholder="Period ${periodNumber}" 
               step="0.01" required>
    `;
    container.appendChild(div);
}

function removeCashFlow() {
    const container = document.getElementById('cashFlowsContainer');
    
    if (container.children.length <= 1) {
        showError('cashFlowsError', 'At least one cash flow is required');
        return;
    }
    
    container.removeChild(container.lastChild);
    clearError('cashFlowsError');
}

// ==================== Example Data Loaders ====================

function loadLoanExample() {
    document.getElementById('loanAmount').value = '30000';
    document.getElementById('annualInterestRate').value = '9';
    document.getElementById('numberOfMonths').value = '24';
    
    // Scroll to form
    document.getElementById('loanForm').scrollIntoView({ behavior: 'smooth' });
}

function loadPVExample() {
    document.getElementById('discountRate').value = '12';
    
    // Set up 5 cash flows
    const container = document.getElementById('cashFlowsContainer');
    container.innerHTML = '';
    
    const exampleCashFlows = [50, 69, 83, 75, 44];
    exampleCashFlows.forEach((value, index) => {
        const div = document.createElement('div');
        div.className = 'cash-flow-input';
        div.innerHTML = `
            <input type="number" class="cash-flow" placeholder="Period ${index + 1}" 
                   step="0.01" value="${value}" required>
        `;
        container.appendChild(div);
    });
    
    // Scroll to form
    document.getElementById('presentValueForm').scrollIntoView({ behavior: 'smooth' });
}

// ==================== Form Reset Functions ====================

function resetLoanForm() {
    document.getElementById('loanForm').reset();
    document.getElementById('loanResult').style.display = 'none';
    clearErrors();
}

function resetPVForm() {
    document.getElementById('presentValueForm').reset();
    document.getElementById('pvResult').style.display = 'none';
    initializeCashFlows();
    clearErrors();
}

// ==================== Error Handling ====================

function showError(elementId, message) {
    const errorElement = document.getElementById(elementId);
    if (errorElement) {
        errorElement.textContent = message;
    }
}

function clearError(elementId) {
    const errorElement = document.getElementById(elementId);
    if (errorElement) {
        errorElement.textContent = '';
    }
}

function clearErrors() {
    const errorElements = document.querySelectorAll('.error-message');
    errorElements.forEach(element => {
        element.textContent = '';
    });
}

function displayError(resultBoxId, message) {
    const resultBox = document.getElementById(resultBoxId);
    const resultContent = document.getElementById(resultBoxId + 'Content');
    
    resultContent.innerHTML = `
        <div style="color: var(--error-color);">
            <strong>Error:</strong> ${message}
        </div>
    `;
    
    resultBox.style.display = 'block';
    resultBox.style.background = '#fff3f3';
    resultBox.style.borderLeftColor = 'var(--error-color)';
}

// Log when page is ready
console.log('Calculator interface ready. CALC is running.');

// Made with Bob
