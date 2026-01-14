Course Project
Title: Proven Automation of an E-Commerce Website
Description:
In this course assignment the student must create and execute automated scripts in Selenium +
Java, for the basic functionalities of a website.
Possible site to automate the tests is:
https://automationexercise.com/
Scenarios to be tested
1. User Registration or Login
• Navigate to the registration or login page.
• Fill in the details (or use existing credentials).
• Verify the display of a success message for login or account notification.
2. Adding a product to the Cart
• From the good options, select one of the products.
• Click “Add to Cart” (Add to Cart).
• Verify that the product is in the cart.
3. Continue Shopping (Checkout)
• Click on the cart icon.
• Start free processes.
• Verify the accuracy of the product details (name, price, quantity) on the free pages.
4. Logout
• Navigate to the account section.
• Click “Logout”.
• Verify that the identity has been logged out (e.g. that the “Sign In” or “Login” button is visible).
The project will be carried out by you and will be presented today, individually.

NOTE: The automation tests must be implemented using Selenium. The solution should be robust and work correctly across all device screen sizes. Elements should be located primarily using unique and stable selectors (such as unique paths or identifiers) whenever possible. If unique selectors are not available, element positioning may be used as a fallback.

The website contains multiple advertisements that may appear randomly during test execution. These pop-ups must be handled proactively to ensure the test flow is not interrupted. All such ads share a common behavior: they append #google_vignette to the end of the URL. The test implementation must detect and close these pop-ups automatically so that all test events can execute successfully.
Think well, make the code efficient and use best practices!