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
