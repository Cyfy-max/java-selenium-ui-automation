# Java Selenium UI Automation

![Java 17](https://img.shields.io/badge/Java-17-blue.svg)
![Selenium](https://img.shields.io/badge/Selenium-4.27.0-brightgreen.svg)
![TestNG](https://img.shields.io/badge/TestNG-7.10.2-red.svg)
![Allure](https://img.shields.io/badge/Allure-Report-yellowgreen.svg)

## Quick Start

```bash
git clone [https://github.com/Cyfy-max/java-selenium-ui-automation.git](https://github.com/Cyfy-max/java-selenium-ui-automation.git)
cd java-selenium-ui-automation
mvn test

# SauceDemo UI Automation Framework

A production-grade, highly scalable UI test automation framework for [SauceDemo](https://www.saucedemo.com/) using **Java 17**, **Selenium 4**, and **TestNG**.

This project serves as a portfolio piece demonstrating modern automation best practices, including thread-safe parallel execution, clean Page Object Model (POM) architecture, and integrated CI/CD pipelines.

## 🚀 Key Features

*   **Selenium 4 Integration**: Leverages Selenium Manager for automated driver binary handling and optimized locator strategies.
*   **Parallel Execution**: Implemented using `ThreadLocal<WebDriver>` to ensure complete test isolation and faster execution cycles.
*   **Robust Page Object Model**: Clean separation of page interactions and test assertions, making the codebase maintainable and readable.
*   **Environment Switching**: Centralized `ConfigReader` supporting multiple environments (QA, Staging, Dev) via Maven profiles.
*   **Comprehensive Reporting**: Integrated **Allure Reports** with automated screenshots and page source attachments on failure.
*   **Code Quality**: Enforced Google Java Style via **Checkstyle** to maintain professional coding standards.
*   **CI/CD Pipeline**: Ready-to-use GitHub Actions workflow for automated regression testing on every pull request.

## 🛠 Tech Stack

*   **Language**: Java 17
*   **Automation**: Selenium WebDriver 4.27.0
*   **Test Runner**: TestNG 7.10.2
*   **Build Tool**: Maven
*   **Reporting**: Allure Reporting 2.29.1
*   **Logging**: SLF4J with Logback
*   **Static Analysis**: Checkstyle (Google Style)

## 📁 Project Structure

```text
.
├── config/
│   └── checkstyle.xml          # Coding standards configuration
├── src/
│   ├── main/
│   │   ├── java/com/portfolio/qa/automation/
│   │   │   ├── config/         # Config loading and environment logic
│   │   │   ├── driver/         # ThreadLocal WebDriver Factory
│   │   │   └── pages/          # Selenium 4 Page Objects (POM)
│   │   └── resources/
│   │       ├── config/         # Environment property files
│   │       └── logback.xml     # Logging configuration
│   └── test/
│       ├── java/com/portfolio/qa/automation/
│       │   ├── base/           # BaseTest with setup/teardown hooks
│       │   ├── listeners/      # TestNG Listeners for Allure reporting
│       │   ├── testdata/       # Centralized @DataProvider methods
│       │   └── tests/          # Modularized test suites
│       └── resources/
│           └── suites/         # TestNG XML suite definitions
├── .github/workflows/ci.yml    # CI/CD pipeline definition
└── pom.xml                     # Project dependencies and build profiles
```

## ⚙️ Design Decisions

### Thread-Safe Driver Management
To support high-speed parallel execution, I implemented a `DriverManager` using `ThreadLocal<WebDriver>`. This ensures that each thread has its own dedicated driver instance, preventing race conditions and test interference—a critical requirement for modern CI environments.

### Reliable Locators
Instead of fragile XPaths or CSS paths, this framework prioritizes the `data-test` attributes provided by SauceDemo. This makes the tests resilient to UI layout changes and aligns with front-end testing best practices.

### Explicit Wait Architecture
A centralized `BasePage` handles all element interactions using `WebDriverWait`. This strategy eliminates the need for flaky `Thread.sleep()` calls and ensures the framework handles asynchronous page loads gracefully.

## 🏃 Getting Started

### Prerequisites
*   JDK 17 or higher
*   Maven 3.8+
*   Chrome, Firefox, or Edge browser installed

### Running Tests
Run all tests in the default configuration:
```bash
mvn clean test
```

Run specific test suites via Maven profiles:
```bash
# Run Smoke tests
mvn test -Psmoke

# Run Full Regression suite in headless mode
mvn test -Pregression -Dheadless=true
```

Switch browsers at runtime:
```bash
mvn test -Dbrowser=firefox
```

### Generating Reports
After running the tests, generate the Allure report:
```bash
mvn allure:serve
```

## 📈 Quality Metrics
*   **Checkstyle**: Run `mvn checkstyle:check -Pcode-quality` to verify code compliance.
*   **Logging**: Detailed execution logs are generated in the console and archived during CI runs.

```markdown

## Test Coverage

| Area / Journey | Automated Scenarios | Key Verification |
| --- | --- | --- |
| Authentication | Valid login, locked/invalid user login, logout | Session redirect, error banners, protected route guard |
| Product Catalog & Sorting | Catalog load, sorting by name (A-Z / Z-A) and price (low-high / high-low) | Item count, order accuracy, price sequence |
| Shopping Cart | Add/remove items, cart badge counter, persistence across navigation | Badge count sync, item details match |
| Checkout End-to-End | Shipping info validation, order summary, order completion | Total calculation, confirmation message, cart reset |


