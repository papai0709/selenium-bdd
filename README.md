# Selenium BDD Test Automation Framework

A comprehensive **Selenium 4 BDD Test Automation Framework** using **Java**, **Cucumber**, **TestNG**, and **Allure Reports**. This framework follows industry best practices and includes modern Selenium 4 features.

## 🚀 Framework Features

### Core Features
- ✅ **Selenium 4** - Latest WebDriver features
- ✅ **BDD with Cucumber** - Behavior-Driven Development
- ✅ **TestNG Integration** - Test execution and management
- ✅ **Page Object Model** - Maintainable and scalable design
- ✅ **Allure Reports** - Rich test reporting
- ✅ **Log4j2** - Comprehensive logging
- ✅ **WebDriverManager** - Automatic driver management
- ✅ **Screenshot on Failure** - Automatic failure screenshots
- ✅ **GitLab CI/CD Pipeline** - Automated test execution

### BDD Features Implemented
- ✅ **Scenario Outline** - Data-driven testing
- ✅ **Cucumber DataTables** - Complex data handling
- ✅ **Tags** - Test categorization (@smoke, @regression, etc.)
- ✅ **Hooks** - Setup and teardown with @Before/@After
- ✅ **TestNG XML** - Multiple test suite configurations

## 📁 Project Structure

```
selenium-bdd-framework/
├── src/
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── automation/
│       │           ├── driver/
│       │           │   └── DriverManager.java          # WebDriver management
│       │           ├── pages/
│       │           │   ├── BasePage.java               # Base Page with common methods
│       │           │   ├── LoginPage.java              # Login Page Object
│       │           │   └── ProductsPage.java           # Products Page Object
│       │           ├── stepdefinitions/
│       │           │   ├── LoginSteps.java             # Login step definitions
│       │           │   ├── ProductSteps.java           # Product step definitions
│       │           │   └── DataTableSteps.java         # DataTable step definitions
│       │           ├── hooks/
│       │           │   └── Hooks.java                  # Cucumber hooks
│       │           ├── runners/
│       │           │   ├── TestRunner.java             # Main TestNG runner
│       │           │   ├── SmokeTestRunner.java        # Smoke tests runner
│       │           │   └── RegressionTestRunner.java   # Regression tests runner
│       │           └── utils/
│       │               ├── ConfigManager.java          # Configuration management
│       │               └── ScreenshotUtil.java         # Screenshot utility
│       └── resources/
│           ├── features/
│           │   ├── Login.feature                       # Login scenarios
│           │   ├── Products.feature                    # Products scenarios
│           │   └── LoginDataTable.feature              # DataTable examples
│           ├── config.properties                       # Configuration file
│           └── log4j2.xml                              # Logging configuration
├── .gitlab-ci.yml                                      # GitLab CI/CD pipeline
├── testng.xml                                          # TestNG configuration
├── pom.xml                                             # Maven dependencies
└── README.md                                           # This file
```

## 🏗️ Execution Flow

The framework follows a structured execution flow:

```
Feature Files → Step Definitions → Page Objects → WebDriver → Application
```

1. **Feature Files** - Define test scenarios in Gherkin
2. **Step Definitions** - Implement feature steps
3. **Page Objects** - Interact with web elements
4. **WebDriver** - Execute browser actions
5. **Application** - Target application under test

## 🔧 Prerequisites

- **Java 17** or higher
- **Maven 3.6+**
- **Chrome Browser** (or Firefox/Edge)
- **Git** (for version control)

## 📦 Dependencies

Key dependencies included in `pom.xml`:

- Selenium 4.27.0
- Cucumber 7.20.1
- TestNG 7.10.2
- Allure 2.29.0
- Log4j2 2.24.1
- WebDriverManager 5.9.2

## ⚙️ Configuration

Update `src/test/resources/config.properties` for your environment:

```properties
# Browser configuration
browser=chrome
headless=false
implicit.wait=10
page.load.timeout=30

# Application URL
app.url=https://www.saucedemo.com

# Screenshot settings
screenshot.on.failure=true
screenshot.directory=target/screenshots
```

## 🚀 Running Tests

### 1. Run All Tests
```bash
mvn clean test
```

### 2. Run Smoke Tests Only
```bash
mvn clean test -Dtest=SmokeTestRunner
```

### 3. Run Regression Tests Only
```bash
mvn clean test -Dtest=RegressionTestRunner
```

### 4. Run with TestNG XML
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

### 5. Run Specific Tags
```bash
mvn clean test -Dcucumber.filter.tags="@smoke"
mvn clean test -Dcucumber.filter.tags="@regression"
mvn clean test -Dcucumber.filter.tags="@login and @positive"
```

### 6. Run in Headless Mode
Update `config.properties`:
```properties
headless=true
```

## 📊 Reports

### Cucumber HTML Report
Located at: `target/cucumber-reports/cucumber-smoke.html`

### Allure Report

#### Generate Report
```bash
mvn allure:serve
```

#### Generate and Open Report
```bash
mvn allure:generate
mvn allure:open
```

The Allure report provides:
- Test execution trends
- Test case details
- Screenshots on failure
- Execution timeline
- Environment information

## 🏷️ Tags Usage

The framework supports multiple tags for test categorization:

- `@smoke` - Critical test cases
- `@regression` - Full regression suite
- `@positive` - Positive scenarios
- `@negative` - Negative scenarios
- `@login` - Login related tests
- `@products` - Product related tests
- `@datatable` - DataTable examples
- `@outline` - Scenario Outline examples

### Tag Combinations
```bash
# Run smoke AND positive tests
mvn test -Dcucumber.filter.tags="@smoke and @positive"

# Run smoke OR regression tests
mvn test -Dcucumber.filter.tags="@smoke or @regression"

# Exclude specific tags
mvn test -Dcucumber.filter.tags="not @negative"
```

## 🐳 GitLab CI/CD Pipeline

The `.gitlab-ci.yml` file defines a complete CI/CD pipeline:

### Pipeline Stages

1. **Checkout** - Code checkout
2. **Build** - Maven compilation
3. **Test** - Execute tests (Smoke/Regression)
4. **Report** - Generate and publish Allure reports

### Pipeline Features

- ✅ Automatic Chrome installation
- ✅ Maven dependency caching
- ✅ Parallel test execution
- ✅ Artifact preservation
- ✅ Allure report generation
- ✅ GitLab Pages publishing

### Trigger Pipeline

```bash
git add .
git commit -m "Run tests"
git push origin main
```

## 🔍 Selenium 4 Features Implemented

1. **New WebDriver API** - Using Selenium 4 API
2. **Duration API** - `Duration.ofSeconds()` instead of deprecated methods
3. **ChromeOptions** - Modern browser options configuration
4. **WebDriverManager** - Automatic driver management
5. **Relative Locators** - Ready for relative locators implementation
6. **Chrome DevTools Protocol** - Ready for CDP implementation

## 📝 Logging

Logs are generated using **Log4j2**:

- **Console Output** - Real-time logging
- **File Output** - `target/logs/test-automation.log`
- **Log Levels** - DEBUG, INFO, WARN, ERROR

View logs:
```bash
tail -f target/logs/test-automation.log
```

## 📸 Screenshots

Screenshots are automatically captured on test failure:

- Location: `target/screenshots/`
- Attached to Allure reports
- Timestamped for easy identification

## 🛠️ Troubleshooting

### Issue: AspectJ Weaving Error (Java 9+)
```
java.lang.RuntimeException: The aspect weaver cannot determine any valid method...
```

**Solution:** This is already fixed in the framework! The `pom.xml` includes:
- AspectJ 1.9.22 (compatible with Java 17-24)
- Required JVM arguments (`--add-opens`) for Java module system
- AspectJ weaver dependency properly configured

See `ASPECTJ_FIX.md` for detailed information.

### Issue: WebDriver not found
```bash
# WebDriverManager handles this automatically
# If issues persist, manually download drivers
```

### Issue: Tests failing in headless mode
```bash
# Add more Chrome options in DriverManager.java
chromeOptions.addArguments("--disable-dev-shm-usage");
chromeOptions.addArguments("--no-sandbox");
```

### Issue: Port already in use
```bash
# Kill existing processes
lsof -ti:4444 | xargs kill -9
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is licensed under the MIT License.

## 👥 Authors

- Framework designed for modern test automation
- Implements industry best practices
- Production-ready architecture

## 📞 Support

For issues or questions:
- Create an issue in the repository
- Review the documentation
- Check logs for detailed error messages

---

## 🎯 Quick Start Example

```bash
# Clone the repository
git clone <repository-url>
cd selenium-bdd-framework

# Install dependencies
mvn clean install -DskipTests

# Run smoke tests
mvn clean test -Dtest=SmokeTestRunner

# View Allure report
mvn allure:serve
```

---

**Happy Testing! 🚀**
