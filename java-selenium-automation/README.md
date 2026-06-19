# Apollo QA Automation — Java Selenium Framework

## Overview
This project contains the automated test suite for the Apollo QA Intern Assignment. It validates core user flows on the [Practice Software Testing](https://practicesoftwaretesting.com) demo e-commerce application using **Java**, **Selenium WebDriver 4**, **TestNG**, and **Maven**.

## Tech Stack
| Component | Technology |
|-----------|------------|
| Language | Java 17 |
| Build Tool | Maven 3.9+ |
| Test Runner | TestNG 7.9 |
| Browser Automation | Selenium WebDriver 4.21 |
| Driver Manager | WebDriverManager 5.8 |
| Design Pattern | Page Object Model (POM) |

## Project Structure
```
java-selenium-automation/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   └── java/
│   │       └── utils/
│   │           └── WebDriverFactory.java   # Driver initialization & config
│   └── test/
│       ├── java/
│       │   ├── pages/                       # Page Object classes
│       │   │   ├── HomePage.java
│       │   │   ├── LoginPage.java
│       │   │   ├── RegisterPage.java
│       │   │   ├── ProductPage.java
│       │   │   └── CartPage.java
│       │   └── tests/                     # Test classes
│       │       ├── RegistrationTest.java
│       │       ├── LoginTest.java
│       │       └── CheckoutFlowTest.java
│       └── resources/
│           └── testng.xml                  # Test suite configuration
```

## Prerequisites
1. **Java Development Kit (JDK) 17** or higher installed and `JAVA_HOME` configured.
2. **Apache Maven 3.9+** installed and available on the system `PATH`.
3. **Google Chrome** browser installed (default browser). Firefox and Edge are also supported.
4. An active internet connection (WebDriverManager downloads drivers automatically).

## Setup Instructions
1. Clone the repository:
   ```bash
   git clone 
   cd java-selenium-automation
   ```
2. (Optional) Verify Maven and Java:
   ```bash
   mvn -v
   java -version
   ```
3. Install dependencies and compile:
   ```bash
   mvn clean compile test-compile
   ```

## Running Tests
### Run the full suite
```bash
mvn clean test
```

### Run a specific test class
```bash
mvn test -Dtest=RegistrationTest
mvn test -Dtest=LoginTest
mvn test -Dtest=CheckoutFlowTest
```

### Run with a different browser
```bash
# Firefox
mvn clean test -Dbrowser=firefox

# Microsoft Edge
mvn clean test -Dbrowser=edge
```

## Test Reports
After execution, TestNG generates reports in two locations:
- `target/surefire-reports/` — Maven Surefire output
- `test-output/` — TestNG HTML and XML reports (index.html)

Open `test-output/index.html` in a browser to view the detailed execution report.

## Automated Test Coverage
| Test Class | Description | Type |
|------------|-------------|------|
| `RegistrationTest` | Fills registration form with unique data and asserts redirect to login. | Positive |
| `LoginTest` | Authenticates with valid credentials and asserts dashboard visibility; also covers invalid password failure. | Positive + Negative |
| `CheckoutFlowTest` | Full E2E flow: login → search → select product → add to cart → checkout → confirm order. | End-to-End |

## Notes
- The framework uses **explicit waits** to handle dynamic page loading and AJAX elements.
- Selectors are based on `data-test` attributes for stability and maintainability.
- For CI/CD pipelines, uncomment the `--headless=new` flag in `WebDriverFactory.java` to run Chrome without a GUI.
- The demo application may reset data periodically; if seeded test accounts are removed, update `TEST_EMAIL` and `TEST_PASSWORD` in `LoginTest` and `CheckoutFlowTest` accordingly.

## Author
**Shahrukh Ali** — QA Automation Intern Assignment  
