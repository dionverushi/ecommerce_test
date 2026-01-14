# E-Commerce Website Automation Testing

Automated testing suite for https://automationexercise.com/ using Selenium WebDriver with Java and TestNG.

## Table of Contents
- [For Beginners: Understanding This Project](#for-beginners-understanding-this-project)
- [Project Overview](#project-overview)
- [Technologies Used](#technologies-used)
- [Architecture Explained](#architecture-explained)
- [How Everything Works Together](#how-everything-works-together)
- [Installation & Running Tests](#installation--running-tests)
- [Test Scenarios](#test-scenarios)
- [Troubleshooting](#troubleshooting)

---

## For Beginners: Understanding This Project

### What is Selenium?

**Selenium WebDriver** is a tool that lets you control a web browser programmatically. Think of it as a robot that can:
- Open web pages
- Click buttons
- Fill in forms
- Read text from the screen
- Verify that things work correctly

Instead of manually testing a website (clicking buttons, filling forms, checking results), we write code that does this automatically.

**Example**: When you test login manually, you:
1. Open the browser
2. Go to the website
3. Click "Login"
4. Type your email and password
5. Click "Submit"
6. Check if login succeeded

With Selenium, we write Java code that does all of this automatically, and we can run it hundreds of times without getting tired!

### Why Automate Testing?

- **Speed**: Run tests in seconds instead of minutes/hours
- **Reliability**: Tests run the same way every time
- **Regression Testing**: Quickly verify old features still work after changes
- **Continuous Testing**: Run tests automatically whenever code changes

### What Does This Project Do?

This project automatically tests 4 main features of an e-commerce website:
1. **User Registration & Login** - Creates account and logs in
2. **Add to Cart** - Adds products to shopping cart
3. **Checkout** - Verifies checkout process works
4. **Logout** - Logs out of the account

---

## Project Overview

This project implements automated test scripts for the core functionalities of an e-commerce website, covering:
- User Registration/Login
- Adding Products to Cart
- Checkout Process
- User Logout

---

## Technologies Used

### Core Technologies

| Technology | Version | Purpose |
|-----------|---------|---------|
| **Java** | 11+ | Programming language for writing tests |
| **Selenium WebDriver** | 4.16.1 | Browser automation tool (controls the browser) |
| **TestNG** | 7.8.0 | Test framework (organizes and runs tests) |
| **Maven** | 3.6+ | Dependency manager (downloads libraries) |
| **WebDriverManager** | 5.6.3 | Auto-downloads browser drivers |

### Design Patterns

- **Page Object Model (POM)** - Separates page structure from test logic (explained below)

---

## Architecture Explained

### Understanding the Folder Structure

```
ecommerce_test_1/
├── src/test/java/com/ecommerce/test/
│   ├── base/           # Foundation classes used by all tests
│   ├── pages/          # Page Object Models (one per webpage)
│   ├── tests/          # Actual test cases
│   └── utils/          # Helper tools
├── src/test/resources/
│   └── config.properties    # Configuration settings
├── pom.xml             # Maven dependencies
└── testng.xml          # Test execution order
```

### The Three-Layer Architecture

```
┌─────────────────────────────────────────────────┐
│               TEST LAYER                        │
│  (UserRegistrationLoginTest.java)               │
│  - What to test                                 │
│  - Test scenarios and assertions                │
└──────────────────┬──────────────────────────────┘
                   │ uses
┌──────────────────▼──────────────────────────────┐
│               PAGE LAYER                        │
│  (HomePage.java, LoginPage.java, etc.)         │
│  - How to interact with pages                   │
│  - Reusable page actions                        │
└──────────────────┬──────────────────────────────┘
                   │ uses
┌──────────────────▼──────────────────────────────┐
│             SELENIUM LAYER                      │
│  (WebDriver, WebElement)                        │
│  - Browser control                              │
│  - Element finding and interaction              │
└─────────────────────────────────────────────────┘
```

### Detailed Component Breakdown

#### 1. **Base Layer** (`base/`)

**BaseTest.java** - The foundation for all tests
```
Purpose:
- Sets up the browser before each test
- Closes the browser after each test
- Handles common setup tasks

Think of it as: The stage manager who sets up the theater before 
                each performance and cleans up after.
```

**Key methods**:
- `setUp()` - Runs before each test (opens browser, maximizes window)
- `tearDown()` - Runs after each test (closes browser)
- `handleGoogleVignetteAd()` - Closes annoying ads

#### 2. **Page Layer** (`pages/`)

Each Java class represents one webpage on the website. This is the **Page Object Model** pattern.

**BasePage.java** - Common functionality for all pages
```
Contains methods used by all pages:
- clickElement() - Safely click any button/link
- typeText() - Type into text boxes
- getText() - Read text from the page
- isElementDisplayed() - Check if something is visible
```

**HomePage.java** - Represents the home page
```java
// Stores element locations (locators)
private By loginLink = By.xpath("//a[@href='/login']");
private By productsLink = By.xpath("//a[@href='/products']");

// Provides actions you can do on the home page
public LoginPage clickLoginLink() {
    clickElement(loginLink);
    return new LoginPage(driver);
}

public ProductsPage clickProductsLink() {
    clickElement(productsLink);
    return new ProductsPage(driver);
}
```

**Why Page Objects?**
```
WITHOUT Page Objects (BAD):
  Test has to know: "Click element at xpath //a[@href='/login']"
  If website changes, fix EVERY test

WITH Page Objects (GOOD):
  Test says: "homePage.clickLoginLink()"
  If website changes, fix ONE place (HomePage.java)
```

**Other Page Classes**:
- **LoginPage.java** - Login and signup forms
- **SignupPage.java** - Registration form
- **ProductsPage.java** - Product listing
- **CartPage.java** - Shopping cart
- **CheckoutPage.java** - Checkout process

#### 3. **Test Layer** (`tests/`)

Contains the actual test scenarios.

**UserRegistrationLoginTest.java** - Tests account creation and login

```java
@Test(priority = 1)
public void testUserRegistration() {
    // Step 1: Create HomePage object
    HomePage homePage = new HomePage(driver);
    
    // Step 2: Click login link (goes to login page)
    LoginPage loginPage = homePage.clickLoginLink();
    
    // Step 3: Fill signup form
    SignupPage signupPage = loginPage.signup(name, email);
    
    // Step 4: Complete registration
    signupPage.fillSignupForm(...);
    
    // Step 5: Save credentials for other tests
    CredentialsManager.saveCredentials(email, password, name);
}
```

**Other Test Classes**:
- **AddToCartTest.java** - Tests adding products to cart
- **CheckoutTest.java** - Tests checkout process
- **LogoutTest.java** - Tests logout functionality

#### 4. **Utils Layer** (`utils/`)

Helper classes that support tests.

**ConfigReader.java** - Reads settings from config.properties
```java
// Loads values like:
// - Which browser to use (Chrome, Firefox, Edge)
// - Timeout values
// - Test user details
```

**WaitHelper.java** - Waits for elements to load
```java
// Web pages take time to load
// This helps wait for elements before interacting
waitForElementVisible(locator);    // Wait until visible
waitForElementClickable(locator);  // Wait until clickable
```

**CredentialsManager.java** - Saves/loads login credentials
```java
// After registration test creates account:
saveCredentials(email, password);

// Other tests retrieve them:
String email = getEmail();
String password = getPassword();
```

---

## How Everything Works Together

### The Complete Flow: Registration Test Example

Let's trace what happens when you run the Registration Test:

```
1. TestNG calls: testUserRegistration()
   ↓
2. BaseTest.setUp() runs FIRST:
   - Creates browser driver (Chrome)
   - Opens browser window
   - Maximizes window
   - Navigates to https://automationexercise.com
   ↓
3. Test code executes:
   
   HomePage homePage = new HomePage(driver);
   ↓
   [HomePage.java receives the driver and can now control the browser]
   ↓
   LoginPage loginPage = homePage.clickLoginLink();
   ↓
   [HomePage finds the login link using XPath and clicks it]
   ↓
   [Browser navigates to /login page]
   ↓
   [Returns a new LoginPage object that represents the new page]
   ↓
   SignupPage signupPage = loginPage.signup(name, email);
   ↓
   [LoginPage fills in signup name and email fields]
   ↓
   [Clicks signup button]
   ↓
   [Browser navigates to signup form page]
   ↓
   [Returns a new SignupPage object]
   ↓
   signupPage.fillSignupForm(password, firstName, ...);
   ↓
   [SignupPage fills all form fields]
   ↓
   [Clicks "Create Account" button]
   ↓
   [Account is created on the website]
   ↓
   CredentialsManager.saveCredentials(email, password, name);
   ↓
   [Saves credentials to last_signup.properties file]
   ↓
4. BaseTest.tearDown() runs LAST:
   - Closes the browser
   - Cleans up resources
```

### Data Flow Diagram

```
config.properties
    ↓ (read by)
ConfigReader
    ↓ (provides data to)
Test Classes ──────→ Create Page Objects ──────→ Control Browser
    ↓                        ↓                           ↓
    └─→ Verify Results       └─→ Perform Actions        └─→ Interact with Website
              ↓
        Assert Pass/Fail
```

### Page Navigation Flow

```
[Test Starts]
    ↓
HomePage.java
    ↓ clickLoginLink()
LoginPage.java
    ↓ signup() or login()
SignupPage.java OR HomePage.java (after login)
    ↓ clickProductsLink()
ProductsPage.java
    ↓ addToCart() → clickViewCart()
CartPage.java
    ↓ proceedToCheckout()
CheckoutPage.java
```

### The Credentials Management System

```
┌─────────────────────────────────────────────────┐
│  1. UserRegistrationLoginTest (Priority 1)     │
│     - Creates new account                       │
│     - Email: testuser1234567890@automation.com  │
│     - Password: Test@123                        │
│     └─→ CredentialsManager.saveCredentials()   │
│         └─→ Saves to: last_signup.properties   │
└──────────────────┬──────────────────────────────┘
                   │
                   ↓
┌──────────────────────────────────────────────────┐
│  last_signup.properties (File Created)           │
│  ┌────────────────────────────────────────────┐  │
│  │ email=testuser1234567890@automation.com    │  │
│  │ password=Test@123                          │  │
│  │ name=John Doe                              │  │
│  │ timestamp=1234567890                       │  │
│  └────────────────────────────────────────────┘  │
└──────────────────┬──────────────────────────────┘
                   │
    ┌──────────────┴───────────────┬───────────────┐
    ↓                              ↓               ↓
┌─────────────┐          ┌──────────────┐   ┌──────────┐
│ CheckoutTest│          │  LogoutTest  │   │LoginTest │
│             │          │              │   │          │
│ Uses saved  │          │  Uses saved  │   │Uses saved│
│ credentials │          │  credentials │   │credentials│
└─────────────┘          └──────────────┘   └──────────┘
```

### Why This Architecture is Powerful

**1. Reusability**
```
Bad Approach:
  Test1: driver.findElement(By.xpath("//a[@href='/login']")).click();
  Test2: driver.findElement(By.xpath("//a[@href='/login']")).click();
  Test3: driver.findElement(By.xpath("//a[@href='/login']")).click();
  
Good Approach (Our Code):
  Test1: homePage.clickLoginLink();
  Test2: homePage.clickLoginLink();
  Test3: homePage.clickLoginLink();
```

**2. Maintainability**
```
If website changes login link from "/login" to "/signin":

Bad Approach: Change in 50 test files ❌
Good Approach: Change in 1 file (HomePage.java) ✅
```

**3. Readability**
```
Bad Approach:
  driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("test@test.com");
  driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys("pass123");
  driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();

Good Approach (Our Code):
  loginPage.login("test@test.com", "pass123");
```

---

## Installation & Running Tests

### Prerequisites

- **Java JDK 11** or higher - [Download here](https://www.oracle.com/java/technologies/downloads/)
- **Maven 3.6** or higher - [Download here](https://maven.apache.org/download.cgi)
- **Chrome Browser** - Or Firefox/Edge (configurable)
- **Internet connection** - For WebDriverManager to download browser drivers

### Installation Steps

1. **Extract/Clone the project**
```bash
cd ecommerce_test_1
```

2. **Install dependencies** (Downloads Selenium, TestNG, etc.)
```bash
mvn clean install -DskipTests
```
This command:
- Reads `pom.xml` file
- Downloads all required libraries
- Compiles the Java code
- Skips running tests (for now)

### Configuration

Edit `src/test/resources/config.properties`:

```properties
# Browser to use
browser=chrome              # Options: chrome, firefox, edge

# Wait times (in seconds)
implicit.wait=10           # How long to wait for elements
explicit.wait=20           # How long to wait for specific conditions
page.load.timeout=30       # How long to wait for pages to load

# Registration details (used by signup test)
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

### Running Tests

#### Option 1: Test Runner Scripts (Easiest)

**Windows:**
```cmd
run_tests.bat
```

**Mac/Linux:**
```bash
chmod +x run_tests.sh
./run_tests.sh
```

You'll see a menu:
```
==========================================
E-Commerce Automation Testing
==========================================

Select test to run:
1. All Tests
2. User Registration/Login Test
3. Add to Cart Test
4. Checkout Test
5. Logout Test
6. Clean and Install Dependencies

Enter choice [1-6]:
```

#### Option 2: Using Maven

**Run all tests:**
```bash
mvn test
```

**Run specific test:**
```bash
mvn test -Dtest=UserRegistrationLoginTest
mvn test -Dtest=AddToCartTest
mvn test -Dtest=CheckoutTest
mvn test -Dtest=LogoutTest
```

### What Happens When You Run Tests?

```
1. Maven reads testng.xml to see which tests to run
   ↓
2. TestNG starts executing tests in order:
   ↓
3. For EACH test:
   a) @BeforeMethod (setUp) runs
      - Opens browser
      - Navigates to website
   b) @Test method runs
      - Executes test scenario
      - Verifies results
   c) @AfterMethod (tearDown) runs
      - Closes browser
   ↓
4. TestNG generates report in test-output/index.html
```

### Understanding Test Output

When tests run, you'll see console output:

```
[INFO] Running TestSuite
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0

Registering new user:
  - Email: testuser1736870400000@automation.com
  - Name: John Doe
✓ Registration Test Passed: User account created successfully
  - Credentials saved to last_signup.properties

Logging in with saved credentials:
  - Email: testuser1736870400000@automation.com
✓ Login Test Passed: User successfully logged in
  - Logged in as John Doe

Selected Product: Blue Top
✓ Add to Cart Test Passed: Product successfully added to cart
  - Product Name: Blue Top
  - Product Price: Rs. 500
  - Product Quantity: 1

...
```

✅ **Green checkmarks** = Test passed  
❌ **Red X marks** = Test failed

---

## Test Scenarios

### 1. User Registration Test (Priority 1)

**What it does:**
- Creates a brand new account on the website
- Saves the credentials for other tests to use

**Step-by-step execution:**
```
1. Open browser → Go to automationexercise.com
2. HomePage: Click "Signup / Login" link
3. LoginPage: Enter name and email (with timestamp for uniqueness)
4. LoginPage: Click "Signup" button
5. SignupPage: Fill complete form:
   - Select title (Mr.)
   - Enter password
   - Select date of birth
   - Enter address details
   - Enter contact information
6. SignupPage: Click "Create Account"
7. CredentialsManager: Save email and password to file
8. Assert: Account created successfully
```

**Code flow:**
```java
HomePage homePage = new HomePage(driver);
LoginPage loginPage = homePage.clickLoginLink();
SignupPage signupPage = loginPage.signup(name, uniqueEmail);
signupPage.fillSignupForm(password, firstName, ...);
CredentialsManager.saveCredentials(uniqueEmail, password, name);
```

### 2. User Login Test (Priority 2)

**What it does:**
- Logs in using credentials from the registration test
- Verifies successful login

**Step-by-step execution:**
```
1. CredentialsManager: Load email and password from file
2. HomePage: Click "Signup / Login" link
3. LoginPage: Enter saved email and password
4. LoginPage: Click "Login" button
5. HomePage: Verify "Logged in as [name]" appears
6. Assert: Login successful
```

### 3. Add to Cart Test

**What it does:**
- Adds a product to shopping cart
- Verifies product appears in cart with correct details

**Step-by-step execution:**
```
1. HomePage: Click "Products" link
2. ProductsPage: Get first product name (e.g., "Blue Top")
3. ProductsPage: Click "Add to Cart" button
4. ProductsPage: Click "View Cart" link
5. CartPage: Verify product is in cart
6. CartPage: Verify product name matches
7. CartPage: Verify price and quantity are displayed
8. Assert: Product successfully added to cart
```

### 4. Checkout Test

**What it does:**
- Logs in, adds product to cart, proceeds to checkout
- Verifies all product details are correct on checkout page

**Step-by-step execution:**
```
1. CredentialsManager: Load saved credentials
2. LoginPage: Log in with saved credentials
3. ProductsPage: Add product to cart
4. CartPage: Get product details (name, price, quantity)
5. CartPage: Click "Proceed to Checkout"
6. CheckoutPage: Verify delivery address is shown
7. CheckoutPage: Verify product details match cart
8. Assert: Checkout page shows correct information
```

### 5. Logout Test

**What it does:**
- Logs in and then logs out
- Verifies user is successfully logged out

**Step-by-step execution:**
```
1. CredentialsManager: Load saved credentials
2. LoginPage: Log in with saved credentials
3. HomePage: Verify user is logged in
4. HomePage: Click "Logout" link
5. Verify: Redirected to /login page
6. Assert: User successfully logged out
```

---

## Understanding Key Concepts

### What are Locators?

**Locators** are ways to find elements on a web page.

```java
// By ID (fastest, most reliable)
By loginButton = By.id("login-btn");

// By XPath (flexible, can find anything)
By loginLink = By.xpath("//a[@href='/login']");

// By CSS Selector
By emailField = By.cssSelector("input[name='email']");
```

Think of locators as addresses:
- ID is like a house number (unique, direct)
- XPath is like "3rd house on the left with a red door" (descriptive path)

### What are Waits?

Web pages take time to load. Waits ensure elements are ready before interacting.

```java
// Implicit Wait (global, applies to all elements)
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

// Explicit Wait (specific elements)
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
wait.until(ExpectedConditions.elementToBeClickable(loginButton));
```

**Why we need waits:**
- Page loads take time
- JavaScript needs to execute
- Elements appear gradually
- Network delays

### What are Assertions?

**Assertions** verify that expected results match actual results.

```java
// Assert element is displayed
Assert.assertTrue(homePage.isUserLoggedIn(), "User is not logged in");

// Assert text matches
Assert.assertEquals(actualName, expectedName, "Names don't match");

// If assertion fails, test fails
```

### What is TestNG?

**TestNG** is a testing framework that:
- Runs tests in specified order (@Test(priority = 1))
- Runs setup before tests (@BeforeMethod)
- Runs cleanup after tests (@AfterMethod)
- Groups tests into suites (testng.xml)
- Generates HTML reports

```java
@BeforeMethod  // Runs before each test
public void setUp() { ... }

@Test(priority = 1)  // Test with priority
public void testRegistration() { ... }

@AfterMethod  // Runs after each test
public void tearDown() { ... }
```

### What is Maven?

**Maven** is a build tool that:
- Manages dependencies (downloads libraries automatically)
- Compiles Java code
- Runs tests
- Packages applications

The `pom.xml` file tells Maven what libraries to download:

```xml
<dependencies>
    <dependency>
        <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>4.16.1</version>
    </dependency>
</dependencies>
```

When you run `mvn test`, Maven:
1. Reads pom.xml
2. Downloads dependencies
3. Compiles code
4. Runs tests
5. Generates reports

---

## Project Features

### Smart Credentials Management

**Problem:** Login tests need valid credentials  
**Solution:** Registration test creates account and saves credentials

```
Registration Test runs FIRST
    ↓
Creates unique account: testuser1736870400000@automation.com
    ↓
Saves to: last_signup.properties
    ↓
All other tests read from: last_signup.properties
    ↓
Login always works! ✅
```

### Google Vignette Ad Handler

**Problem:** Google shows popup ads that interrupt tests  
**Solution:** Automatically detect and close them

```java
protected void handleGoogleVignetteAd() {
    if (driver.getCurrentUrl().contains("#google_vignette")) {
        driver.navigate().back();  // Go back to previous page
    }
}
```

This runs automatically:
- After page loads
- Before clicking elements
- Ensures tests don't fail due to ads

### Responsive Design Support

Tests work on any screen size because we:
- Maximize browser window
- Use explicit waits for elements to load
- Scroll to elements before clicking

---

## Troubleshooting

### Common Issues and Solutions

#### 1. WebDriver not found

**Error:** `WebDriver not found` or `ChromeDriver not found`

**Solution:**
- Check internet connection
- WebDriverManager will auto-download drivers
- Verify browser is installed
- Try: `mvn clean install -DskipTests` to re-download dependencies

#### 2. Element not found

**Error:** `NoSuchElementException` or `Element not found`

**Causes:**
- Page hasn't loaded yet
- Element locator changed on website
- Element is hidden or not visible

**Solutions:**
- Increase wait times in config.properties
- Check if website structure changed
- Update locators in page classes

#### 3. Tests fail on different screen sizes

**Solution:**
- Browser window is automatically maximized
- If still failing, add scroll commands
- Check if elements are in viewport

#### 4. Credentials not found

**Error:** `No saved credentials found`

**Solution:**
```bash
# Run registration test first
mvn test -Dtest=UserRegistrationLoginTest

# Or run all tests (registration runs first automatically)
mvn test
```

#### 5. Maven build fails

**Error:** Compilation errors or dependency issues

**Solution:**
```bash
# Clean and reinstall
mvn clean install -DskipTests

# Verify Java and Maven versions
java -version   # Should be 11 or higher
mvn -version    # Should be 3.6 or higher
```

---

## Test Reports

After running tests, reports are generated in two locations:

### 1. TestNG Reports
**Location:** `test-output/index.html`

Open this file in a browser to see:
- ✅ Passed tests (green)
- ❌ Failed tests (red)
- ⏭️ Skipped tests (yellow)
- Detailed error messages
- Execution time for each test

### 2. Maven Surefire Reports
**Location:** `target/surefire-reports/`

Contains:
- XML reports (for CI/CD systems)
- Text summary files
- Individual test results

---

## Learning Resources

### To Learn More About:

**Selenium:**
- Official Docs: https://www.selenium.dev/documentation/
- Tutorial: https://www.guru99.com/selenium-tutorial.html

**Page Object Model:**
- https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/

**TestNG:**
- Official Docs: https://testng.org/doc/documentation-main.html

**Maven:**
- Official Guide: https://maven.apache.org/guides/

**Java:**
- Oracle Tutorials: https://docs.oracle.com/javase/tutorial/

---

## Summary: The Big Picture

```
┌─────────────────────────────────────────────────────────────┐
│                    YOUR TEST PROJECT                        │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  1. CONFIGURATION (config.properties)                       │
│     └─→ Browser, timeouts, user details                     │
│                                                             │
│  2. BASE SETUP (BaseTest.java)                              │
│     └─→ Opens browser, closes browser                       │
│                                                             │
│  3. PAGE OBJECTS (pages/*.java)                             │
│     └─→ Represents each webpage                             │
│     └─→ Contains locators and actions                       │
│                                                             │
│  4. TESTS (tests/*.java)                                    │
│     └─→ Uses page objects to test scenarios                 │
│     └─→ Verifies results with assertions                    │
│                                                             │
│  5. UTILITIES (utils/*.java)                                │
│     └─→ Helper methods                                      │
│     └─→ Configuration reading                               │
│     └─→ Credentials management                              │
│                                                             │
└─────────────────────────────────────────────────────────────┘
                        ↓
        All work together to automate testing
                        ↓
        Browser opens → Tests run → Results verified
```

**Key Takeaways:**
1. **Selenium** controls the browser automatically
2. **Page Objects** organize code by webpage (reusable, maintainable)
3. **Tests** use page objects to execute scenarios
4. **Assertions** verify expected vs actual results
5. **TestNG** runs tests and generates reports
6. **Maven** manages dependencies and builds the project

**Remember:** The goal is to automate manual testing. Instead of clicking buttons yourself, you write code that does it for you, making testing faster, more reliable, and repeatable!

---

## Contact

For questions or issues, please refer to the course instructor.

**Note**: This project is created for educational purposes as part of a course assignment on automated testing with Selenium and Java.
