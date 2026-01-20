# COBOL Financial Calculator - Web Application

A modern web-based financial calculator application converted from legacy COBOL programs. This application provides the same financial calculation functionality as the original COBOL programs (COBCALC, COBLOAN, COBVALU) with an interactive web interface.

The COBOL code for this application was copied from: https://www.ibm.com/docs/en/debug-for-zos/16.0.x?topic=mode-example-sample-cobol-program-debugging


## 🎯 Features

- **Loan Payment Calculator**: Calculate monthly payments for loans with specified principal, interest rate, and term
- **Present Value Calculator**: Calculate the present value of a series of future cash flows
- **Modern Web Interface**: Responsive, user-friendly HTML/CSS/JavaScript frontend
- **REST API**: Spring Boot backend with RESTful endpoints
- **Input Validation**: Client-side and server-side validation
- **Example Data**: Pre-loaded examples matching original COBOL test data

## 📋 Original COBOL Programs

This application replicates the functionality of three COBOL programs:

1. **COBCALC**: Main orchestration program that processes commands
2. **COBLOAN**: Calculates loan payment amounts using the annuity formula
3. **COBVALU**: Calculates present value for a series of cash flows

## 🏗️ Architecture

```
┌─────────────────────────────────────────┐
│         Web Browser (Frontend)          │
│  HTML5 + CSS3 + JavaScript (Vanilla)    │
└──────────────┬──────────────────────────┘
               │ HTTP/REST
               │
┌──────────────▼──────────────────────────┐
│      Spring Boot Application (Backend)   │
│  ┌────────────────────────────────────┐ │
│  │   REST Controller                  │ │
│  │   /api/loan                        │ │
│  │   /api/present-value               │ │
│  └────────────┬───────────────────────┘ │
│               │                          │
│  ┌────────────▼───────────────────────┐ │
│  │   Service Layer                    │ │
│  │   - LoanCalculatorService          │ │
│  │   - PresentValueCalculatorService  │ │
│  └────────────┬───────────────────────┘ │
│               │                          │
│  ┌────────────▼───────────────────────┐ │
│  │   Utility Layer                    │ │
│  │   - FinancialCalculator            │ │
│  └────────────────────────────────────┘ │
└─────────────────────────────────────────┘
```

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Web browser (Chrome, Firefox, Safari, or Edge)

### Installation

1. **Clone or download the project**
   ```bash
   cd cobol-calculator-web
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Open your web browser
   - Navigate to: `http://localhost:8080`
   - The web interface will load automatically

### Alternative: Run as JAR

```bash
mvn clean package
java -jar target/cobol-calculator-web-1.0.0.jar
```

## 📖 Usage

### Loan Payment Calculator

Calculate monthly payment for a loan:

1. Enter the **Loan Amount** (e.g., 30000)
2. Enter the **Annual Interest Rate** as a percentage (e.g., 9 for 9%)
3. Enter the **Number of Months** (e.g., 24)
4. Click **Calculate Payment**

**Example (from COBLOAN):**
- Loan Amount: $30,000
- Interest Rate: 9%
- Term: 24 months
- **Result**: Monthly payment of $1,371.53

### Present Value Calculator

Calculate present value of future cash flows:

1. Enter the **Discount Rate** as a percentage (e.g., 12 for 12%)
2. Enter cash flows for each period
3. Use **+ Add Period** to add more cash flows
4. Use **- Remove Period** to remove the last cash flow
5. Click **Calculate Present Value**

**Example (from COBVALU):**
- Discount Rate: 12%
- Cash Flows: 50, 69, 83, 75, 44
- **Result**: Present value of $246.04

## 🧪 Testing

### Run Unit Tests

```bash
mvn test
```

### Run Specific Test Class

```bash
mvn test -Dtest=LoanCalculatorServiceTest
mvn test -Dtest=PresentValueCalculatorServiceTest
```

### Test Coverage

The test suite includes:
- Service layer unit tests
- Financial calculation verification
- Edge case testing (zero interest, high rates, etc.)
- Output formatting validation

## 🔌 API Endpoints

### Loan Payment Calculation

**Endpoint:** `POST /api/loan`

**Request Body:**
```json
{
  "loanAmount": 30000,
  "annualInterestRate": 0.09,
  "numberOfMonths": 24
}
```

**Response:**
```json
{
  "monthlyPayment": 1371.53,
  "formattedPayment": "$1,371.53",
  "message": "COBLOAN: Repayment amount for a 24 month loan of $30,000.00 at 9.0% interest is: $1,371.53",
  "success": true
}
```

### Present Value Calculation

**Endpoint:** `POST /api/present-value`

**Request Body:**
```json
{
  "interestRate": 0.12,
  "cashFlows": [50, 69, 83, 75, 44]
}
```

**Response:**
```json
{
  "presentValue": 246.04,
  "formattedValue": "$246.04",
  "message": "COBVALU: Present value for rate of 12.0% given amounts 50, 69, 83, 75, 44 is: $246.04",
  "success": true
}
```

### Health Check

**Endpoint:** `GET /api/health`

**Response:** `CALC is running`

## 📐 Financial Formulas

### Loan Payment (Annuity)

```
Monthly Payment = P × [r(1+r)^n] / [(1+r)^n - 1]

Where:
  P = Principal (loan amount)
  r = Monthly interest rate (annual rate / 12)
  n = Number of months
```

### Present Value

```
PV = Σ(CF_i / (1+r)^i) for i = 1 to n

Where:
  CF_i = Cash flow at period i
  r = Discount rate per period
  n = Number of periods
```

## 🗂️ Project Structure

```
cobol-calculator-web/
├── pom.xml                                 # Maven configuration
├── README.md                               # This file
├── src/
│   ├── main/
│   │   ├── java/com/ibm/cobol/
│   │   │   ├── CalculatorApplication.java # Spring Boot main class
│   │   │   ├── controller/
│   │   │   │   └── CalculatorController.java
│   │   │   ├── service/
│   │   │   │   ├── LoanCalculatorService.java
│   │   │   │   └── PresentValueCalculatorService.java
│   │   │   ├── model/
│   │   │   │   ├── LoanRequest.java
│   │   │   │   ├── LoanResponse.java
│   │   │   │   ├── PresentValueRequest.java
│   │   │   │   └── PresentValueResponse.java
│   │   │   └── util/
│   │   │       └── FinancialCalculator.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/
│   │           ├── index.html
│   │           ├── css/styles.css
│   │           └── js/calculator.js
│   └── test/
│       └── java/com/ibm/cobol/service/
│           ├── LoanCalculatorServiceTest.java
│           └── PresentValueCalculatorServiceTest.java
├── COBCALC                                 # Original COBOL program
├── COBLOAN                                 # Original COBOL program
└── COBVALU                                 # Original COBOL program
```

## 🔧 Configuration

Application settings can be modified in `src/main/resources/application.properties`:

```properties
# Server port (default: 8080)
server.port=8080

# Application name
spring.application.name=cobol-calculator-web

# Logging level
logging.level.com.ibm.cobol=DEBUG
```

## 🌐 Browser Compatibility

- Chrome 90+
- Firefox 88+
- Safari 14+
- Edge 90+

## 📝 Notes

- Interest rates should be entered as percentages (e.g., 9 for 9%, not 0.09)
- The API expects decimal format (e.g., 0.09 for 9%)
- Maximum 99 cash flow periods for present value calculations
- All currency values are formatted with 2 decimal places

## 🤝 Contributing

This is a demonstration project converting COBOL to Java. Contributions for improvements are welcome.

## 📄 License

This project is provided as-is for educational and demonstration purposes.

## 👥 Credits

Converted from original COBOL programs:
- COBCALC - Main calculator orchestration
- COBLOAN - Loan payment calculation
- COBVALU - Present value calculation

---

**CALC Begins.** 🚀