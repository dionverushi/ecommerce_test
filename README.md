# E-Commerce Website Automation Testing

Automated testing suite for https://automationexercise.com/ using Selenium WebDriver with Java and TestNG.

## Project Overview

This project implements automated test scripts for the core functionalities of an e-commerce website, covering:
- User Registration/Login
- Adding Products to Cart
- Checkout Process
- User Logout

## Technologies Used

- **Java 11**
- **Selenium WebDriver 4.16.1**
- **TestNG 7.8.0**
- **Maven** (Dependency Management)
- **WebDriverManager 5.6.3** (Automated driver management)
- **Page Object Model** (Design Pattern)

## Project Structure

```
ecommerce_test_1/
├── src/
│   └── test/
│       ├── java/
│       │   └── com/ecommerce/test/
│       │       ├── base/
│       │       │   └── BaseTest.java          # Base test setup
│       │       ├── pages/
│       │       │   ├── BasePage.java          # Base page with common methods
│       │       │   ├── HomePage.java          # Home page object
│       │       │   ├── LoginPage.java         # Login/Signup page object
│       │       │   ├── SignupPage.java        # Registration page object
│       │       │   ├── ProductsPage.java      # Products page object
│       │       │   ├── CartPage.java          # Cart page object
│       │       │   └── CheckoutPage.java      # Checkout page object
│       │       ├── tests/
│       │       │   ├── UserRegistrationLoginTest.java
│       │       │   ├── AddToCartTest.java
│       │       │   ├── CheckoutTest.java
│       │       │   └── LogoutTest.java
│       │       └── utils/
│       │           ├── ConfigReader.java        # Configuration reader
│       │           ├── WaitHelper.java          # Explicit wait utilities
│       │           └── CredentialsManager.java  # Signup credentials manager
│       └── resources/
│           ├── config.properties                # Test configuration
│           └── last_signup.properties           # Auto-generated credentials
├── pom.xml                                      # Maven dependencies
├── testng.xml                                   # TestNG suite configuration
├── run_tests.sh                                 # Test runner (Mac/Linux)
├── run_tests.bat                                # Test runner (Windows)
└── README.md
```

## Features

### 1. Robust Design
- **Page Object Model (POM)** pattern for maintainability
- **Explicit waits** for reliable element interactions
- **WebDriverManager** for automatic driver management
- **Responsive design** support across different screen sizes

### 2. Smart Credentials Management
- **Signup-First Approach**: Registration test runs first (Priority 1)
- **Auto-Save**: Credentials saved to `last_signup.properties` after signup
- **Reliable Login**: All subsequent tests use saved credentials
- **Always Works**: Login never fails due to expired/invalid credentials

### 3. Google Vignette Ad Handler
Automatically detects and handles Google Vignette ads that append `#google_vignette` to URLs:
```java
protected void handleGoogleVignetteAd() {
    if (driver.getCurrentUrl().contains("#google_vignette")) {
        driver.navigate().back();
    }
}
```

### 4. Stable Element Locators
Uses unique and stable selectors:
- XPath with data attributes (`data-qa`)
- ID selectors where available
- Fallback to structural XPath when necessary

### 5. Comprehensive Test Coverage
All four required scenarios are fully automated:
- ✅ User login and registration
- ✅ Adding products to cart
- ✅ Checkout process verification
- ✅ User logout

## Prerequisites

- **Java JDK 11** or higher
- **Maven 3.6** or higher
- **Chrome Browser** (or Firefox/Edge - configurable)
- **Internet connection** (for WebDriverManager to download drivers)

## Installation

1. **Clone or extract the project**:
```bash
cd ecommerce_test_1
```

2. **Install dependencies**:
```bash
mvn clean install -DskipTests
```

## Configuration

Edit `src/test/resources/config.properties` to customize:

```properties
# Browser: chrome, firefox, or edge
browser=chrome

# Test credentials (fallback only - not required)
test.email=fallback@automation.com
test.password=Test@123

# User details for registration (used by signup test)
test.firstname=John
test.lastname=Doe
test.company=Test Company
test.address=123 Test Street
test.country=United States
test.state=California
test.city=Los Angeles
test.zipcode=90001
test.mobile=1234567890
```

**Note**: The `test.email` and `test.password` in config are fallback values. The tests primarily use credentials from `last_signup.properties` which is auto-generated after the first registration test runs.

## Running Tests

### Option 1: Using Test Runner Scripts (Recommended)

**Mac/Linux:**
```bash
chmod +x run_tests.sh
./run_tests.sh
```

**Windows:**
```cmd
run_tests.bat
```

Both scripts provide an interactive menu to run specific tests or all tests.

### Option 2: Using Maven Directly

**Run all tests** (recommended for first run):
```bash
mvn test
```
This runs UserRegistrationLoginTest first, creating an account and saving credentials.

**Run specific test:**
```bash
mvn test -Dtest=UserRegistrationLoginTest
mvn test -Dtest=AddToCartTest
mvn test -Dtest=CheckoutTest
mvn test -Dtest=LogoutTest
```

**Run with TestNG XML:**
```bash
mvn test -DsuiteXmlFile=testng.xml
```

### ⚠️ Important Notes

- **Always run UserRegistrationLoginTest first** or run all tests together
- Subsequent tests (Checkout, Logout) depend on saved credentials from registration
- If tests fail due to missing credentials, run: `mvn test -Dtest=UserRegistrationLoginTest`

## Test Scenarios (Detailed)

### 1. User Registration Test (Priority 1)
- Navigates to signup page
- Generates unique email (timestamp-based)
- Fills complete registration form with user details
- Creates new account
- **Saves credentials to `last_signup.properties` for future tests**

### 2. User Login Test (Priority 2)
- Loads saved credentials from registration
- Navigates to login page
- Enters saved email and password
- Verifies successful login message
- Confirms "Logged in as" text is displayed

### 3. Add to Cart Test
- Navigates to products page
- Selects first product
- Adds product to cart
- Verifies product appears in cart with correct details
- Validates price and quantity display

### 4. Checkout Test
- Logs in with saved credentials from registration
- Navigates to products page
- Adds product to cart
- Proceeds to checkout
- Verifies product details (name, price, quantity) on checkout page
- Confirms delivery address is displayed

### 5. Logout Test
- Logs in with saved credentials from registration
- Verifies user is logged in
- Clicks logout button
- Verifies redirect to login page
- Confirms user is logged out

## Best Practices Implemented

1. **Separation of Concerns**: Page objects separate page structure from test logic
2. **DRY Principle**: Common methods in BasePage and BaseTest
3. **Explicit Waits**: Reliable element interactions using WebDriverWait
4. **Configuration Management**: Externalized configuration in properties file
5. **Error Handling**: Try-catch blocks for ad handling and edge cases
6. **Assertions**: Comprehensive TestNG assertions with meaningful messages
7. **Logging**: Console output for test execution visibility
8. **Clean Code**: Simple, readable, and well-documented code [[memory:6505742]]

## Known Limitations

- Each registration creates a new account (timestamp-based unique emails)
- If `last_signup.properties` is deleted, run registration test first
- Some elements may change if website updates its structure
- Ad handling covers Google Vignette; other ad types may need additional handling

## Troubleshooting

### WebDriver not found:
- WebDriverManager should auto-download drivers
- Check internet connection
- Verify browser version compatibility

### Element not found errors:
- Website structure may have changed
- Update locators in respective page objects
- Increase wait times in config.properties

### Test fails due to ads:
- Ad handler is implemented in BasePage
- If new ad types appear, extend the handler method

## Reports

Test results are generated in:
- `target/surefire-reports/` (Maven reports)
- `test-output/` (TestNG reports)

Open `test-output/index.html` for detailed test results.

## Contact

For questions or issues, please refer to the course instructor.

---

**Note**: This project is created for educational purposes as part of a course assignment on automated testing with Selenium and Java.
