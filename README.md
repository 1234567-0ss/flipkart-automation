# Flipkart Automation Framework

> End-to-end regression test suite for Flipkart built with **Java 11 + Selenium + Cucumber (BDD) + TestNG + ExtentReports**

---

## Tech Stack

| Tool | Purpose |
|---|---|
| Java 11 | Core language |
| Selenium WebDriver 4 | Browser automation |
| Cucumber 7 (BDD) | Gherkin feature files / step definitions |
| TestNG | Test runner & assertions |
| Maven | Build & dependency management |
| WebDriverManager | Auto-downloads browser drivers (no manual setup) |
| ExtentReports 5 | Rich HTML test reports with screenshots |
| Log4j2 | Structured logging |
| Page Object Model | Maintainable, reusable page classes |

---

## Project Structure

```
flipkart-automation/
├── pom.xml                                   # Maven dependencies
├── src/
│   ├── main/java/com/flipkart/
│   │   ├── pages/                            # Page Object Model classes
│   │   │   ├── BasePage.java                 # Common Selenium helpers
│   │   │   ├── HomePage.java
│   │   │   ├── LoginPage.java
│   │   │   ├── SearchPage.java
│   │   │   ├── ProductPage.java
│   │   │   ├── CartPage.java
│   │   │   ├── CheckoutPage.java
│   │   │   └── WishlistPage.java
│   │   └── utils/
│   │       ├── ConfigReader.java             # Reads config.properties
│   │       ├── DriverManager.java            # Thread-safe WebDriver (ThreadLocal)
│   │       └── ScreenshotUtil.java           # Screenshot capture on failure
│   └── test/
│       ├── java/com/flipkart/
│       │   ├── runner/
│       │   │   └── TestRunner.java           # @CucumberOptions entry point
│       │   └── stepdefinitions/
│       │       ├── Hooks.java                # Before/After scenario hooks
│       │       ├── LoginSteps.java
│       │       ├── HomeSteps.java
│       │       ├── SearchSteps.java
│       │       ├── CartSteps.java
│       │       ├── PurchaseSteps.java
│       │       └── WishlistSteps.java
│       └── resources/
│           ├── features/                     # Gherkin BDD scenarios
│           │   ├── Login.feature
│           │   ├── Search.feature
│           │   ├── Cart.feature
│           │   ├── Purchase.feature
│           │   └── Wishlist.feature
│           ├── config/
│           │   └── config.properties         # Browser, URL, credentials
│           ├── testng.xml                    # TestNG suite
│           ├── extent.properties             # ExtentReports config
│           ├── extent-config.xml             # Report theme/title
│           └── log4j2.xml                    # Logging config
```

---

## Setup & Run

### Prerequisites
- Java 11+
- Maven 3.6+
- Google Chrome (browser driver is auto-managed)

### 1. Clone the repository
```bash
git clone https://github.com/YOUR_USERNAME/flipkart-automation.git
cd flipkart-automation
```

### 2. Update test credentials
Edit `src/test/resources/config/config.properties`:
```properties
email=your_flipkart_email@gmail.com
password=YourPassword@123
```

### 3. Run all regression tests
```bash
mvn test
```

### 4. Run only smoke tests
```bash
mvn test -Dcucumber.filter.tags="@smoke"
```

### 5. Run a specific module
```bash
mvn test -Dcucumber.filter.tags="@login"
mvn test -Dcucumber.filter.tags="@search"
mvn test -Dcucumber.filter.tags="@cart"
mvn test -Dcucumber.filter.tags="@purchase"
mvn test -Dcucumber.filter.tags="@wishlist"
```

### 6. Run in headless mode (CI/CD)
Set `headless=true` in `config.properties`, or override:
```bash
mvn test -Dbrowser=chrome -Dheadless=true
```

---

## Test Reports

After execution, reports are generated at:

| Report | Location |
|---|---|
| **ExtentReport (HTML)** | `target/extent-reports/ExtentReport.html` |
| **Cucumber HTML** | `target/cucumber-reports/cucumber-html-report.html` |
| **Cucumber JSON** | `target/cucumber-reports/cucumber.json` |
| **Logs** | `target/logs/flipkart-automation.log` |
| **Screenshots** | `target/screenshots/` |

> Screenshots are automatically captured on test failure and embedded in the ExtentReport.

---

## Test Coverage

| Module | Scenarios | Tags |
|---|---|---|
| Login | Valid login, invalid credentials, blank password, data-driven | `@login` |
| Search | Product search, sorting (price/rating/popularity), data-driven | `@search` |
| Cart | Add to cart, increase quantity, remove item | `@cart` |
| Purchase | Add to checkout, Buy Now, address & COD selection | `@purchase` |
| Wishlist | Add, move to cart, remove, data-driven | `@wishlist` |

---

## Key Design Principles

- **Page Object Model** — each page is a separate class; locators and actions are never mixed with test logic
- **BDD with Gherkin** — scenarios written in plain English so non-technical stakeholders can read and validate test cases
- **ThreadLocal WebDriver** — safe for parallel execution without browser session conflicts
- **Data-driven testing** — `Scenario Outline` + `Examples` tables for multi-case coverage with zero code duplication
- **Automatic failure screenshots** — every failed scenario captures and embeds a screenshot in the report

---

## CI/CD Integration (GitHub Actions)

Add `.github/workflows/regression.yml` to run on every push:

```yaml
name: Flipkart Regression Suite
on: [push, pull_request]
jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v3
      - uses: actions/setup-java@v3
        with: { java-version: '11', distribution: 'temurin' }
      - run: mvn test -Dheadless=true
      - uses: actions/upload-artifact@v3
        if: always()
        with:
          name: ExtentReport
          path: target/extent-reports/
```

---

## Author

**Your Name**  
QA Automation Engineer  
[LinkedIn](https://linkedin.com/in/your-profile) | [GitHub](https://github.com/YOUR_USERNAME)
