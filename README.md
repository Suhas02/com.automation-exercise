# Automation Exercise - Selenium Test Automation Framework

A comprehensive Selenium WebDriver-based test automation framework for the [Automation Exercise](https://automationexercise.com) website, built with Java, TestNG, and the Page Object Model (POM) design pattern.

---

## Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 22 | Programming Language |
| Selenium WebDriver | 4.41.0 | Browser Automation |
| TestNG | 7.12.0 | Test Framework |
| Maven | - | Build & Dependency Management |
| Allure | 2.32.0 | Test Reporting |
| ExtentReports | 5.1.2 | HTML Test Reporting |
| Log4j | 2.25.3 | Logging |
| Apache POI | 5.5.1 | Excel Data Handling |
| Lombok | 1.18.42 | Boilerplate Reduction |
| WebDriverManager | 6.3.3 | Driver Management |

---

## Project Structure

```
com.automation-exercise/
├── pom.xml                          # Maven configuration
├── src/
│   └── test/
│       ├── java/
│       │   ├── Base/
│       │   │   └── baseclass.java             # Base test setup (driver init, teardown)
│       │   ├── Pages/                         # Page Object Model classes
│       │   │   ├── Homepage.java
│       │   │   ├── SignUpLoginPage.java
│       │   │   ├── AccountCreationdetails.java
│       │   │   ├── AccountCreatedConfirmation.java
│       │   │   ├── ContactUsPage.java
│       │   │   ├── ProductsPage.java
│       │   │   ├── ProductDetails.java
│       │   │   ├── TestCasesPage.java
│       │   │   ├── DeleteUser.java
│       │   │   └── DeleteUserConfirmation.java
│       │   ├── testcases/                     # Test classes
│       │   │   ├── basetest.java
│       │   │   ├── RegisterUser.java
│       │   │   ├── CorrectCredentials.java
│       │   │   ├── inCorrectCredentials.java
│       │   │   ├── LogoutUser.java
│       │   │   ├── existingUser.java
│       │   │   ├── SuccessfulContact.java
│       │   │   ├── Verifytestcases.java
│       │   │   ├── productVerification.java
│       │   │   ├── searchProduct.java
│       │   │   └── Subscription.java
│       │   └── utils/                         # Utility classes
│       │       ├── browser.java
│       │       ├── ExtentManager.java
│       │       └── PropertyReader.java
│       └── resources/
│           ├── config.properties              # Browser & URL configuration
│           └── testfile.txt                   # Test upload file
├── allure-results/                            # Allure report data
└── test-report.html                           # Extent HTML report
```

---

## Test Cases Covered

| # | Test Case | Class | Description |
|---|-----------|-------|-------------|
| TC01 | Register User | `RegisterUser` | Register a new user with full account details |
| TC02 | Login with Correct Credentials | `CorrectCredentials` | Login and verify user is logged in |
| TC03 | Login with Incorrect Credentials | `inCorrectCredentials` | Verify error message for invalid login |
| TC04 | Logout User | `LogoutUser` | Login then logout and verify navigation to login page |
| TC05 | Register Existing User | `existingUser` | Verify error for duplicate email registration |
| TC06 | Contact Us Form | `SuccessfulContact` | Submit contact form and verify success |
| TC07 | Verify Test Cases Page | `Verifytestcases` | Navigate and verify Test Cases page |
| TC08 | Verify Product Details | `productVerification` | Verify ALL PRODUCTS page and product detail info |
| TC09 | Search Product | `searchProduct` | Search for a product and verify results |
| TC10 | Verify Subscription | `Subscription` | Subscribe via footer and verify success message |

---

## Design Patterns

- **Page Object Model (POM)** — Each page is represented by a dedicated class under `Pages/`, encapsulating locators and actions.
- **Base Class Inheritance** — Common setup/teardown logic in `baseclass.java`, inherited by all test classes.
- **Explicit Waits** — `WebDriverWait` with `ExpectedConditions` used throughout for reliable element interaction.
- **Configuration-Driven** — Browser and URL managed via `config.properties`.

---

## Prerequisites

- **Java JDK 22** or higher
- **Maven** installed and available on PATH
- **Chrome / Firefox / Edge** browser installed
- **Git** (for version control)

---

## Setup & Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/<your-username>/com.automation-exercise.git
   cd com.automation-exercise
   ```

2. **Install dependencies**
   ```bash
   mvn clean install -DskipTests
   ```

3. **Configure browser** (optional — defaults to Chrome)

   Edit `src/test/resources/config.properties`:
   ```properties
   browsername=chrome
   url=https://automationexercise.com
   ```
   Supported browsers: `chrome`, `firefox`, `edge`

---

## Running Tests

### Run all tests
```bash
mvn clean test
```

### Run a specific test class
```bash
mvn clean test -Dtest=CorrectCredentials
```

### Run multiple test classes
```bash
mvn clean test -Dtest=CorrectCredentials,LogoutUser,searchProduct
```

---

## Test Reports

### Extent Reports
After test execution, open `test-report.html` in a browser.

### Allure Reports
```bash
# Generate and open Allure report
allure serve allure-results
```

---

## Configuration

| Property | Description | Default |
|----------|-------------|---------|
| `browsername` | Browser to run tests | `chrome` |
| `url` | Application URL | `https://automationexercise.com` |

---

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-test`)
3. Commit your changes (`git commit -m 'Add new test case'`)
4. Push to the branch (`git push origin feature/new-test`)
5. Open a Pull Request

---

## License

This project is for educational and testing purposes only.
