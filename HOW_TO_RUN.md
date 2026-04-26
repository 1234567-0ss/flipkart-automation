# How to Run — Flipkart Automation Framework
### Step-by-Step Guide for Any Windows / Mac / Linux Machine

---

## What This Project Does

This is a **Selenium + Cucumber + TestNG** automation framework that tests Flipkart's core user flows:
- Login (valid, invalid, blank password)
- Product Search (search, sort by price/rating/popularity)
- Shopping Cart (add, increase quantity, remove)
- Purchase / Checkout flow
- Wishlist (add, move to cart, remove)

Tests run in **Chrome** and produce a rich **HTML report** with screenshots on failure.

---

## Prerequisites

| Requirement | Version | Notes |
|---|---|---|
| **Git** | Any | To clone the project |
| **PowerShell** | 5.1+ | Pre-installed on Windows 10/11 |
| **Internet connection** | — | Only needed for first-time setup (downloads JDK + Maven automatically) |
| **Chrome browser** | Any recent | Already installed on your machine |

> **Java and Maven do NOT need to be pre-installed.**  
> The `setup.ps1` script downloads portable versions directly into the project folder.

---

## Step 1 — Clone the Repository

Open a terminal (PowerShell on Windows, Terminal on Mac/Linux) and run:

```bash
git clone https://github.com/YOUR_GITHUB_USERNAME/flipkart-automation.git
cd flipkart-automation
```

---

## Step 2 — One-Time Setup (Downloads JDK 17 + Maven)

> **Run this only once per machine.** After setup, skip directly to Step 4 on future runs.

### Windows (PowerShell)

```powershell
Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass
.\setup.ps1
```

> If you see a security prompt asking "Do you want to run this script?" → type **R** and press Enter.

**What setup.ps1 does:**
- Downloads **Eclipse Temurin JDK 17** (~180 MB) into `tools\jdk17\`
- Downloads **Apache Maven 3.9.6** (~10 MB) into `tools\maven\`
- No admin rights required — everything goes inside the project folder

---

## Step 3 — Configure Test Credentials

Open this file in any text editor:

```
src\test\resources\config\config.properties
```

Update the email and password with a **real Flipkart account**:

```properties
email=your_flipkart_email@gmail.com
password=YourPassword@123
```

> **Note:** Login tests require a valid account. Search, Cart, and Wishlist tests work without login.

Other settings you can change:

| Setting | Default | Options |
|---|---|---|
| `browser` | `chrome` | `chrome`, `firefox`, `edge` |
| `headless` | `false` | `true` (no browser window, good for CI) |
| `explicitWait` | `15` | Seconds to wait for elements |

---

## Step 4 — Run the Tests

### Option A — Double Click (Easiest)

Double-click **`run.cmd`** in the project folder.  
A terminal window opens, Chrome launches, and tests run automatically.

---

### Option B — PowerShell (Recommended)

Open PowerShell in the project folder and run:

```powershell
Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass

# Run full regression suite (all tests)
.\run.ps1

# Run only quick smoke tests (~5 min)
.\run.ps1 -Tags "@smoke"

# Run only login tests
.\run.ps1 -Tags "@login"

# Run only search tests
.\run.ps1 -Tags "@search"

# Run only cart tests
.\run.ps1 -Tags "@cart"

# Run only purchase tests
.\run.ps1 -Tags "@purchase"

# Run only wishlist tests
.\run.ps1 -Tags "@wishlist"

# Run without browser window (headless mode)
.\run.ps1 -Headless
```

---

### Option C — Maven Command (Advanced)

If you already have Java and Maven installed globally:

```bash
# Full regression
mvn test

# Specific tag
mvn test -Dcucumber.filter.tags="@smoke"

# Headless mode
mvn test -Dheadless=true

# Combine tags with headless
mvn test -Dcucumber.filter.tags="@smoke" -Dheadless=true
```

---

## Step 5 — View the Test Report

After tests finish, open this file in your browser:

```
target\extent-reports\ExtentReport.html
```

**What the report shows:**
- Pass / Fail status of every test scenario
- Step-by-step execution log
- Screenshot automatically attached to every failed test
- Test duration and timestamps
- Dark-theme dashboard with charts

To open it quickly from PowerShell:
```powershell
Start-Process "target\extent-reports\ExtentReport.html"
```

Other report locations:

| Report | Path |
|---|---|
| ExtentReport (main) | `target\extent-reports\ExtentReport.html` |
| Cucumber HTML | `target\cucumber-reports\cucumber-html-report.html` |
| Cucumber JSON | `target\cucumber-reports\cucumber.json` |
| Log file | `target\logs\flipkart-automation.log` |
| Screenshots | `target\screenshots\` |

---

## Tag Reference

| Tag | What Runs |
|---|---|
| `@regression` | All tests (default) |
| `@smoke` | Critical path only — fastest run |
| `@login` | All login scenarios |
| `@search` | All search + sort scenarios |
| `@cart` | Add to cart, quantity, remove |
| `@purchase` | Checkout flow |
| `@wishlist` | Wishlist add/move/remove |
| `@negative` | Error / invalid input scenarios |

---

## Project Structure (Quick Reference)

```
flipkart-automation/
├── setup.ps1                      ← Run once on first use
├── run.ps1                        ← Main test runner (PowerShell)
├── run.cmd                        ← Double-click runner (Windows)
├── pom.xml                        ← Maven project & all dependencies
│
├── src/main/java/com/flipkart/
│   ├── pages/                     ← Page Object Model classes
│   │   ├── BasePage.java          ← Common Selenium helpers
│   │   ├── HomePage.java
│   │   ├── LoginPage.java
│   │   ├── SearchPage.java
│   │   ├── ProductPage.java
│   │   ├── CartPage.java
│   │   ├── CheckoutPage.java
│   │   └── WishlistPage.java
│   └── utils/
│       ├── ConfigReader.java      ← Reads config.properties
│       ├── DriverManager.java     ← Thread-safe WebDriver
│       └── ScreenshotUtil.java    ← Auto screenshot on failure
│
├── src/test/java/com/flipkart/
│   ├── runner/
│   │   └── TestRunner.java        ← Entry point (@CucumberOptions)
│   └── stepdefinitions/
│       ├── Hooks.java             ← Before/After each scenario
│       ├── LoginSteps.java
│       ├── HomeSteps.java
│       ├── SearchSteps.java
│       ├── CartSteps.java
│       ├── PurchaseSteps.java
│       └── WishlistSteps.java
│
└── src/test/resources/
    ├── features/                  ← Gherkin BDD test scenarios
    │   ├── Login.feature
    │   ├── Search.feature
    │   ├── Cart.feature
    │   ├── Purchase.feature
    │   └── Wishlist.feature
    ├── config/config.properties   ← Browser, URL, credentials
    ├── testng.xml                 ← TestNG suite config
    ├── extent.properties          ← Report config
    └── log4j2.xml                 ← Logging config
```

---

## Troubleshooting

### Chrome doesn't open / ChromeDriver error
- Make sure Chrome is installed on the machine
- WebDriverManager auto-downloads the matching ChromeDriver — no manual download needed
- If Chrome was recently updated, run `mvn test` once to let WebDriverManager download the new driver

### `setup.ps1` is blocked by Windows
Run this first in PowerShell:
```powershell
Set-ExecutionPolicy -Scope Process -ExecutionPolicy Bypass
```

### Tests fail with timeout / element not found
- Flipkart's UI changes frequently — locators in the Page classes may need updating
- Increase `explicitWait` in `config.properties` (try 20 or 30)
- Check your internet connection speed

### Login tests fail
- Verify credentials in `config.properties` are correct
- Flipkart may require OTP for new devices — log in manually once in Chrome to whitelist the device

### `net::ERR_SSL_PROTOCOL_ERROR`
- Your network/company firewall is blocking Flipkart
- Try on a personal WiFi network or mobile hotspot

### Report not generated
- Make sure at least one test ran (even a failure generates the report)
- Check `target/extent-reports/` folder exists after the run

---

## Running on Mac / Linux

The `setup.ps1` and `run.ps1` are PowerShell scripts. On Mac/Linux with PowerShell installed:

```bash
# Install PowerShell on Mac
brew install --cask powershell

# Then run
pwsh setup.ps1
pwsh run.ps1
```

**Or use Maven directly if you have Java + Maven installed:**
```bash
export JAVA_HOME=/path/to/jdk17
mvn test -Dcucumber.filter.tags="@smoke"
```

---

## Author

**Mohamed Habish**  
QA Automation Engineer  
Tools: Java · Selenium · Cucumber · TestNG · Maven · ExtentReports  
