# AutomationExercise QA Project

Manual and automated testing project for [automationexercise.com](https://automationexercise.com), covering the **Registration** and **Login** flows. Built as part of the ITBootcamp Software Testing (Manual + Automation) program.

## Overview

This project demonstrates a full QA workflow: manual test design and bug reporting, followed by automated UI test coverage using Selenium WebDriver and the Page Object Model.

## Technologies Used

- **Java** – core programming language
- **Selenium WebDriver** – browser automation
- **TestNG** – test framework and execution
- **Page Object Model (POM)** – design pattern for maintainable test code
- **Maven** – dependency management and build
- **WebDriverManager** – automatic driver binary management

## Project Structure

```
├── src/main/java/
│   ├── BaseTest/
│   │   └── BaseTest.java          # Shared setup/teardown, browser config, helper methods
│   └── Pages/
│       ├── HomePage.java          # Home page elements and actions
│       ├── LoginPage.java         # Login/Signup form elements and actions
│       ├── SignupPage.java        # Account registration form elements and actions
│       └── AccountCreatedPage.java # Post-registration confirmation page
│
├── src/test/java/Tests/
│   └── RegistrationTest.java      # 15 automated test cases for registration flow
│
└── manual-testing/
    ├── test-cases/
    │   └── TestCasesForRegistrationForm - Automation Exercise.xlsx   # Manual test case documentation
    └── bug-reports/
        ├── bug-report-invalid-email-signup.docx
        ├── bug-report-contact-us-invalid-email.docx
        ├── bug-report-footer-subscription-email.docx
        ├── bug-report-footer-subscription-duplicate-email.docx
        └── bug-report-zipcode.docx
```

## Automated Test Coverage

`RegistrationTest.java` includes 15 test cases covering both positive and negative registration scenarios:

- Successful registration with valid mandatory fields
- Signup rejection for an existing email
- Account deletion and email reuse for re-registration
- Validation errors for empty required fields (name, email, password, first/last name, address, state, city, zipcode, mobile number)
- Invalid email format handling

## Manual Testing

The `manual-testing/` folder contains:

- **Test Cases** – structured test case documentation for the registration form, covering positive, negative, and edge-case scenarios
- **Bug Reports** – documented defects found during manual exploratory testing, including invalid email handling, footer subscription issues, and zipcode field validation

## How to Run

1. Clone the repository
2. Open the project in IntelliJ IDEA (or any IDE with Maven support)
3. Let Maven resolve dependencies from `pom.xml`
4. Run `RegistrationTest.java` via TestNG (Chrome browser required; WebDriverManager handles the driver automatically)

## Author

Luka Lukic — Junior QA Tester
