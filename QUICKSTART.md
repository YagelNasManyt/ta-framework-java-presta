# Quick Start Guide

Follow these steps to get the framework up and running quickly.

## 1. Prerequisites Check

Ensure you have the following installed:

```bash
# Check Java version (should be 21 or higher)
java -version

# Check Gradle (optional, wrapper is included)
gradle --version
```

## 2. Initial Setup

```bash
# 1. Navigate to project directory
cd ta-framework-java-presta

# 2. Build the project and download dependencies
./gradlew clean build

# 3. Install Playwright browsers
# Option A: Using Maven
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"

# Option B: Using Playwright CLI (if installed globally)
playwright install

# Option C: Using npm (if you have Node.js)
npx playwright install
```

## 3. Configure Your Application

Edit `src/main/resources/config.properties`:

```properties
# Update this to your application URL
base.url=https://your-application-url.com

# Choose browser: chromium, firefox, or webkit
browser=chromium

# Set to false to see browser window during test execution
headless=true
```

## 4. Run Your First Test

```bash
# Run all tests
./gradlew test

# Run in headed mode (see browser)
./gradlew test -Dheadless=false

# Run with specific browser
./gradlew test -Dbrowser=firefox

# Run specific test class
./gradlew test --tests LoginTest
```

## 5. View Test Results

### Console Output
Test results are displayed in the console after execution.

### Allure Report
```bash
# Generate and open Allure report
./gradlew allureReport
./gradlew allureServe
```

The report will open in your default browser with detailed test results, including:
- Test execution timeline
- Screenshots (for failed tests)
- Test logs
- Step-by-step execution details

## 6. Customize for Your Application

### Create Your First Page Object

Create a new file in `src/main/java/com/presta/pages/`:

```java
package com.presta.pages;

import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class YourPage extends BasePage {
    
    // Define your locators
    private static final String BUTTON = "#my-button";
    
    public YourPage(Page page) {
        super(page);
    }
    
    @Step("Click the button")
    public void clickButton() {
        click(BUTTON);
    }
}
```

### Create Your First Test

Create a new file in `src/test/java/com/presta/tests/`:

```java
package com.presta.tests;

import com.presta.base.BaseTest;
import com.presta.pages.YourPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Epic("Your Epic")
@Feature("Your Feature")
public class YourTest extends BaseTest {

    @Test
    @DisplayName("Your Test Name")
    @Severity(SeverityLevel.CRITICAL)
    public void testYourScenario() {
        YourPage yourPage = new YourPage(page);
        
        // Navigate
        page.navigate(config.getBaseUrl());
        
        // Perform actions
        yourPage.clickButton();
        
        // Add assertions
        // assertTrue(condition);
    }
}
```

## 7. Common Commands

```bash
# Clean build
./gradlew clean build

# Run tests with custom properties
./gradlew test -Dbase.url=https://staging.example.com -Dheadless=false

# Run tests and generate report
./gradlew clean test allureReport allureServe

# Run specific test tag
./gradlew test --tests "*smoke*"
```

## 8. Debugging Tips

### Run Single Test in Debug Mode
```bash
./gradlew test --tests YourTest.testYourScenario -Dheadless=false
```

### Enable Verbose Logging
Edit `src/main/resources/logback.xml` and change:
```xml
<root level="DEBUG">
```

### Capture Screenshots
Screenshots are automatically captured on test failures.
Enable for all tests in `config.properties`:
```properties
screenshot.on.failure=true
```

## 9. Next Steps

1. **Update Page Objects**: Replace example page objects with your application pages
2. **Add More Tests**: Create test classes for your test scenarios
3. **Configure CI/CD**: Use the included GitHub Actions workflow
4. **Customize Reports**: Update Allure properties for your issue tracker
5. **Add Test Data**: Create JSON files in `src/test/resources/testdata/`

## 10. Troubleshooting

### Issue: Playwright browsers not found
**Solution**: Run `playwright install` or `mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"`

### Issue: Tests fail immediately
**Solution**: Check your `base.url` in config.properties is accessible

### Issue: Gradle build fails
**Solution**: 
```bash
./gradlew clean build --refresh-dependencies
```

### Issue: Port already in use for Allure
**Solution**: 
```bash
# Kill existing Allure process
pkill -f allure
# Or use a different port
./gradlew allureServe --port 8081
```

## Need Help?

- Check the main [README.md](README.md) for detailed documentation
- Review example tests in `src/test/java/com/presta/tests/`
- Consult [Playwright documentation](https://playwright.dev/java/)
- Consult [Allure documentation](https://docs.qameta.io/allure/)

Happy Testing! 🚀

