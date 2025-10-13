# Test Automation Framework - Java + Playwright

A robust test automation framework built with Java, Playwright, Gradle, JUnit 5, and Allure reporting.

## 🏗️ Framework Architecture

This framework follows best practices for test automation:

- **Page Object Model (POM)** - Separation of page logic from test logic
- **Page Components** - Reusable UI components shared across pages
- **Gradle** - Build and dependency management
- **JUnit 5** - Test execution framework
- **Allure** - Rich test reporting
- **Playwright** - Modern browser automation
- **SLF4J/Logback** - Comprehensive logging

## 📁 Project Structure

```
ta-framework-java-presta/
├── src/
│   ├── main/
│   │   ├── java/com/presta/
│   │   │   ├── config/          # Configuration management
│   │   │   ├── components/      # Reusable page components
│   │   │   ├── pages/           # Page Object classes
│   │   │   ├── utils/           # Utility classes
│   │   │   └── listeners/       # Test listeners
│   │   └── resources/
│   │       ├── config.properties
│   │       ├── allure.properties
│   │       └── logback.xml
│   └── test/
│       ├── java/com/presta/
│       │   ├── base/            # Base test class
│       │   └── tests/           # Test classes
│       └── resources/
│           └── testdata/        # Test data files
├── build.gradle
├── settings.gradle
└── gradle.properties
```

## 🚀 Getting Started

### Prerequisites

- Java 21 or higher
- Gradle 7.0 or higher

### Installation

1. **Clone the repository**
   ```bash
   git clone <your-repo-url>
   cd ta-framework-java-presta
   ```

2. **Install dependencies**
   ```bash
   ./gradlew clean build
   ```

3. **Install Playwright browsers**
   ```bash
   mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"
   ```
   Or use the Playwright CLI directly:
   ```bash
   playwright install
   ```

## ⚙️ Configuration

Edit `src/main/resources/config.properties` to configure the framework:

```properties
# Application URL
base.url=https://example.com

# Browser: chromium, firefox, webkit
browser=chromium

# Run in headless mode
headless=true

# Timeout in milliseconds
timeout=30000

# Video recording
record.video=false

# Screenshot on failure
screenshot.on.failure=true
```

## 🧪 Running Tests

### Run all tests
```bash
./gradlew test
```

### Run tests with custom browser
```bash
./gradlew test -Dbrowser=firefox
```

### Run tests in headed mode
```bash
./gradlew test -Dheadless=false
```

### Run tests with custom URL
```bash
./gradlew test -Dbase.url=https://staging.example.com
```

### Run specific test class
```bash
./gradlew test --tests LoginTest
```

### Run tests with tags
```bash
./gradlew test --tests "*LoginTest*"
```

## 📊 Generating Reports

### Allure Report

1. **Generate Allure report**
   ```bash
   ./gradlew allureReport
   ```

2. **Open Allure report**
   ```bash
   ./gradlew allureServe
   ```

The report will be available at `build/reports/allure-report/`

## 🔧 Framework Components

### ConfigManager
Manages application configuration from properties file and system properties.

### BrowserManager
Handles browser initialization, context creation, and cleanup. Supports thread-safe parallel execution.

### BasePage
Parent class for all page objects, contains common page interactions and component initialization.

### BaseComponent
Parent class for all reusable UI components (Header, Footer, Sidebar, Modal, etc.).

### Page Components
Reusable UI components that can be shared across multiple pages:
- **HeaderComponent** - Application header/navigation
- **FooterComponent** - Application footer
- **SidebarComponent** - Sidebar navigation
- **ModalComponent** - Modal dialogs
- See [COMPONENTS.md](COMPONENTS.md) for detailed documentation

### BaseTest
Parent class for all test classes, handles setup and teardown.

### AllureListener
JUnit extension that captures screenshots on test failures and adds test metadata to Allure reports.

## 📝 Writing Tests

### Example Test

```java
@Epic("Authentication")
@Feature("Login Functionality")
public class LoginTest extends BaseTest {

    @Test
    @DisplayName("Successful Login Test")
    @Description("Verify that a user can login with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    @Tag("smoke")
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(page);
        
        loginPage.navigateToLoginPage(config.getBaseUrl() + "/login");
        loginPage.login("user@example.com", "password123");
        
        assertTrue(loginPage.isSuccessMessageDisplayed());
    }
}
```

### Creating a New Page Object

```java
public class HomePage extends BasePage {
    
    // Locators
    private static final String LOGO = ".company-logo";
    private static final String MENU_BUTTON = "#menu-btn";
    
    public HomePage(Page page) {
        super(page);
    }
    
    @Step("Click menu button")
    public void clickMenu() {
        click(MENU_BUTTON);
    }
    
    @Step("Verify logo is visible")
    public boolean isLogoVisible() {
        return isVisible(LOGO);
    }
}
```

### Using Page Components

```java
public class DashboardPage extends BasePage {
    private SidebarComponent sidebar;
    
    public DashboardPage(Page page) {
        super(page);
    }
    
    public SidebarComponent getSidebar() {
        if (sidebar == null) {
            sidebar = new SidebarComponent(page);
        }
        return sidebar;
    }
    
    // Use components in page methods
    public void navigateToReports() {
        getSidebar().navigateToReports();
    }
    
    public void searchFromHeader(String query) {
        getHeader().search(query);
    }
}
```

See [COMPONENTS.md](COMPONENTS.md) for detailed component documentation.

## 🎯 Best Practices

1. **Use meaningful test names** with `@DisplayName` annotation
2. **Add proper tags** for test categorization
3. **Use Allure annotations** (@Step, @Description, etc.) for better reporting
4. **Keep page objects clean** - one page object per page
5. **Use wait strategies** - leverage Playwright's auto-waiting
6. **Externalize test data** - use JSON files for test data
7. **Log important actions** - use SLF4J logger
8. **Handle errors gracefully** - use try-catch where appropriate

## 🔄 Continuous Integration

### GitHub Actions Example

```yaml
name: Test Automation

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    
    steps:
      - uses: actions/checkout@v3
      
      - name: Set up JDK 21
        uses: actions/setup-java@v3
        with:
          java-version: '21'
          distribution: 'temurin'
      
      - name: Install Playwright
        run: mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install --with-deps"
      
      - name: Run tests
        run: ./gradlew test
      
      - name: Generate Allure Report
        if: always()
        run: ./gradlew allureReport
      
      - name: Upload Allure Results
        if: always()
        uses: actions/upload-artifact@v3
        with:
          name: allure-results
          path: build/allure-results
```

## 🛠️ Troubleshooting

### Browser not launching
- Ensure Playwright browsers are installed: `playwright install`
- Check if Java version is 11 or higher

### Tests failing in CI
- Run in headless mode: `-Dheadless=true`
- Install system dependencies for Playwright

### Gradle build issues
- Clean build: `./gradlew clean build --refresh-dependencies`
- Check Java version: `java -version`

## 📚 Resources

- [Playwright Documentation](https://playwright.dev/java/)
- [JUnit 5 Documentation](https://junit.org/junit5/docs/current/user-guide/)
- [Allure Documentation](https://docs.qameta.io/allure/)
- [Gradle Documentation](https://docs.gradle.org/)

## 📄 License

This project is licensed under the MIT License.

## 👥 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

