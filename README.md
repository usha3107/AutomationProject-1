# HerokuApp Automation Framework

A UI test automation framework for [The Internet (herokuapp)](https://the-internet.herokuapp.com/), a website built for practising test automation. It is written in **Java** with **Selenium WebDriver**, **TestNG** and **Maven**, and follows the **Page Object Model (POM)** design pattern. Results are written to an **Extent HTML report**, with a screenshot for every failed test.

## Tech Stack

| Tool | Version | Purpose |
|---|---|---|
| Java | 17 | Programming language |
| Selenium WebDriver | 4.25.0 | Browser automation |
| TestNG | 7.10.2 | Test runner, assertions, data providers |
| Maven | 3.x | Build and dependency management |
| Extent Reports | 5.1.2 | HTML test report |

## Features

- Page Object Model: page classes hold locators and actions, test classes hold checks
- Data-driven testing with TestNG `@DataProvider`
- Explicit waits through a reusable `WaitUtils` class, with no `Thread.sleep()`
- Cross-browser support (Chrome, Firefox, Edge) chosen in the config file
- Headless mode
- Configuration kept in one file, with command-line overrides
- Automatic screenshots on failure
- HTML report generated through a TestNG listener
- Test groups (`smoke`, `regression`) for running a subset

## Project Structure

```
herokuapp-automation/
├── pom.xml                         # dependencies and build settings
├── testng.xml                      # test suite: which classes to run
├── README.md
└── src/
    ├── main/
    │   ├── java/
    │   │   ├── base/
    │   │   │   ├── BaseClass.java        # opens the browser before each test, closes it after
    │   │   │   └── DriverFactory.java    # creates Chrome / Firefox / Edge
    │   │   ├── pages/
    │   │   │   ├── LoginPage.java        # /login
    │   │   │   ├── ElementsPage.java     # /add_remove_elements/
    │   │   │   ├── TablePage.java        # /tables
    │   │   │   └── ControlsPage.java     # /dropdown and /checkboxes
    │   │   ├── utils/
    │   │   │   ├── ConfigReader.java     # reads config.properties
    │   │   │   ├── WaitUtils.java        # explicit waits
    │   │   │   ├── ScreenshotUtil.java   # saves failure screenshots
    │   │   │   └── ExtentManager.java    # sets up the HTML report
    │   │   └── listeners/
    │   │       ├── TestListener.java     # writes results to the report
    │   │       ├── RetryAnalyzer.java    # optional retry logic (not enabled)
    │   │       └── RetryTransformer.java # optional retry logic (not enabled)
    │   └── resources/
    │       └── config.properties         # URL, browser, timeout, credentials
    └── test/java/tests/
        ├── LoginTest.java
        ├── ElementsTest.java
        ├── TableTest.java
        ├── ControlsTest.java
        ├── LogoutTest.java
        ├── DataLoginTest.java
        ├── DataElementsTest.java
        ├── KeyPressTest.java
        ├── InputsTest.java
        └── DemoFailSkipTest.java
```

## Test Coverage

The suite has **157 test runs** (23 test methods plus data-driven runs).

| Test class | Runs | What it checks |
|---|---|---|
| `LoginTest` | 7 | Valid login, 5 invalid combinations, login page display |
| `ElementsTest` | 4 | Adding and removing elements |
| `TableTest` | 5 | Row count, sorting by name and by amount, both directions |
| `ControlsTest` | 3 | Dropdown (2 options) and checkboxes |
| `LogoutTest` | 2 | Logout, and opening a secure page without login |
| `DataLoginTest` | 40 | 20 wrong usernames and 20 wrong passwords |
| `DataElementsTest` | 35 | Adding 1 to 20 elements, and add-then-remove combinations |
| `KeyPressTest` | 26 | Typing each letter from A to Z |
| `InputsTest` | 20 | Typing different values into a number field |
| `DemoFailSkipTest` | 15 | 10 intentional failures and 5 skipped tests |

### Expected results

| Result | Count |
|---|---|
| Passed | 142 |
| Failed | 10 |
| Skipped | 5 |

The failures and skips are **deliberate**, so that the report and screenshots can be shown for every result type:

- 9 tests assert a wrong page title on purpose.
- 1 test (`brokenImagesTest`) fails because the practice site contains broken images by design.
- 5 tests are skipped with `SkipException` to represent features not automated yet.

All of them are in `DemoFailSkipTest.java`.

> **Note:** IntelliJ IDEA's test runner also counts `@BeforeMethod` and `@AfterMethod` configuration methods, so its total can be higher than 157. The Extent report shows the 157 actual test runs.

## Prerequisites

- JDK 17
- Maven 3.6 or later
- Google Chrome (Firefox or Edge if you change the browser)
- Internet access (Selenium Manager downloads the matching browser driver automatically)

## Setup

```bash
git clone <your-repository-url>
cd herokuapp-automation
```

## Running the Tests

Run the full suite:

```bash
mvn clean test
```

Because some tests fail on purpose, Maven ends with `BUILD FAILURE`. This is expected.

Useful options:

```bash
# run in another browser
mvn clean test -Dbrowser=firefox

# run without opening a browser window
mvn clean test -Dheadless=true

# run only the smoke tests
mvn clean test -Dgroups=smoke
```

You can also run `testng.xml` directly from your IDE (right-click the file and choose **Run**).

## Configuration

Settings are in `src/main/resources/config.properties`:

| Key | Meaning |
|---|---|
| `url` | Website address |
| `browser` | `chrome`, `firefox` or `edge` |
| `headless` | `true` to run without a visible browser window |
| `timeout` | Maximum explicit wait in seconds |
| `username` / `password` | Demo login of the practice site |

Any value can be overridden from the command line with `-Dkey=value`, and the command-line value takes priority over the file.

## Reports and Screenshots

After a run:

- `reports/ExtentReport.html` is the HTML report. Open it in a browser.
- `screenshots/` holds a screenshot for every failed test.

## How It Works

```
mvn clean test
 -> Maven Surefire plugin reads testng.xml
   -> TestNG runs each test class
     -> BaseClass.setup(): DriverFactory opens the browser and loads the URL
     -> test method calls page class methods, which use WaitUtils and Selenium
     -> Assert decides pass, fail or skip
     -> TestListener writes the result to the report (screenshot on failure)
     -> BaseClass.tearDown(): the browser closes
```

Every test gets a fresh browser, so tests are independent of one another.
