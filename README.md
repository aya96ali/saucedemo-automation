# SauceDemo Automation

Automation testing project for the [SauceDemo](https://www.saucedemo.com/) website using Selenium WebDriver, Java, and TestNG.

## Tools
- Java 17
- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)

## Test Cases
| Test Class | Scenarios |
|---|---|
| LoginTest | Valid login, Wrong password |
| CartTest | Add product to cart, Remove product from cart |
| CheckoutTest | Complete checkout flow |

## Project Structure
```
src/test/java
├── base   → BaseTest (opens and closes the browser)
├── pages  → Page classes (locators and actions)
└── tests  → Test classes
```

## How to Run
1. Clone the project.
2. Open it in Eclipse or IntelliJ as a Maven project.
3. Right-click `testng.xml` and choose **Run As → TestNG Suite**.
