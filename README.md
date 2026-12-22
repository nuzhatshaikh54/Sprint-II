 Practice Shop Automation 

--About the Project--
Practice Shop Automation is a Java-based test automation project that tests a small online shop website through the browser. The shop is a single HTML page with a login, product quantity buttons, a cart and a checkout form, built for practising Selenium. This project demonstrates the practical use of Selenium WebDriver, TestNG and Maven to automate a complete user journey.

** Technologies Used
- Java 17
- Selenium WebDriver 4
- TestNG 7
- Maven
- Eclipse IDE
- Google Chrome
- HTML, CSS and JavaScript (for the practice website)

** Features
- Login with valid and invalid data
- Data-driven testing with a TestNG DataProvider
- Add and remove products using the + and − buttons
- Check cart count and total price in rupees (₹)
- Remove an item from the checkout page
- Validate mandatory fields and invalid email format
- Select a state from a dropdown, a delivery radio button and a terms checkbox
- Complete an end-to-end purchase and verify the confirmation message
- Reusable helper methods and a common BaseTest class
- Run all tests together using testng.xml

** Project Structure
- `practice-shop.html` – The practice website that is tested.
- `BaseTest.java` – Opens and closes Chrome and holds the helper methods.
- `LoginTest.java` – Login test cases.
- `CartTest.java` – Cart and quantity test cases.
- `CheckoutTest.java` – Checkout and validation test cases.
- `testng.xml` – Runs all test classes together.
- `pom.xml` – Maven dependencies.

** How to Run
1. Clone the repository and import it into Eclipse as a Maven project.
2. Right-click the project, then Maven, then Update Project.
3. Make sure `practice-shop.html` is available at the path used in `BaseTest.java`.
4. Right-click `testng.xml`, then Run As, then TestNG Suite.

** Purpose
This project was developed as part of my learning journey in test automation to strengthen my understanding of Selenium WebDriver, TestNG, locators, assertions, data-driven testing and test reporting.

Author:
Nuzhat Shaikh
