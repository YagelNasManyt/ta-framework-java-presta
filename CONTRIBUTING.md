# Contributing Guidelines

Thank you for considering contributing to this test automation framework! This document provides guidelines and best practices for contributing.

## 🎯 Code of Conduct

- Be respectful and professional
- Welcome newcomers and help them learn
- Focus on constructive feedback
- Maintain a positive and inclusive environment

## 🚀 Getting Started

1. **Fork the repository**
2. **Clone your fork**
   ```bash
   git clone https://github.com/your-username/ta-framework-java-presta.git
   cd ta-framework-java-presta
   ```
3. **Create a feature branch**
   ```bash
   git checkout -b feature/your-feature-name
   ```

## 📋 Development Guidelines

### Code Style

#### Java Conventions
- Follow standard Java naming conventions
- Use meaningful variable and method names
- Keep methods focused and small (single responsibility)
- Add JavaDoc comments for public methods
- Use `@Step` annotations for Allure reporting

#### Example:
```java
/**
 * Logs in to the application with provided credentials
 * 
 * @param username User's email or username
 * @param password User's password
 */
@Step("Login with username: {username}")
public void login(String username, String password) {
    enterUsername(username);
    enterPassword(password);
    clickLoginButton();
}
```

### Page Objects

#### Best Practices
- One page object per application page/component
- Keep locators as private constants
- Use descriptive locator names
- Prefer CSS selectors over XPath
- Use user-facing attributes (data-testid, aria-label)

#### Template:
```java
public class ExamplePage extends BasePage {
    
    // Locators
    private static final String ELEMENT_LOCATOR = "css-selector";
    
    public ExamplePage(Page page) {
        super(page);
    }
    
    @Step("Action description")
    public void performAction() {
        click(ELEMENT_LOCATOR);
    }
}
```

### Test Classes

#### Best Practices
- Use descriptive test names with `@DisplayName`
- Add `@Description` for test documentation
- Use appropriate `@Severity` levels
- Tag tests for categorization (`@Tag`)
- One assertion per test when possible
- Follow AAA pattern (Arrange, Act, Assert)

#### Template:
```java
@Epic("Epic Name")
@Feature("Feature Name")
public class ExampleTest extends BaseTest {
    
    @Test
    @DisplayName("Descriptive Test Name")
    @Description("Detailed description of what this test does")
    @Severity(SeverityLevel.CRITICAL)
    @Tag("smoke")
    public void testExample() {
        // Arrange
        ExamplePage page = new ExamplePage(page);
        
        // Act
        page.performAction();
        
        // Assert
        assertTrue(page.isElementVisible());
    }
}
```

### Adding New Features

1. **Create an issue** describing the feature
2. **Discuss the approach** before implementation
3. **Write tests** for new functionality
4. **Update documentation** (README, QUICKSTART)
5. **Follow coding standards**

### Adding New Dependencies

1. **Justify the dependency** - explain why it's needed
2. **Check compatibility** with existing dependencies
3. **Update build.gradle** with version specification
4. **Document usage** in README if applicable

## 🧪 Testing Your Changes

### Before Submitting

```bash
# 1. Run all tests
./gradlew clean test

# 2. Generate reports
./gradlew allureReport

# 3. Check for build errors
./gradlew build

# 4. Format your code
# (Add formatter if configured)
```

### Writing Tests

- Add unit tests for utility methods
- Ensure all tests pass before submitting
- Don't commit commented-out code
- Remove debug statements

## 📝 Commit Guidelines

### Commit Message Format

```
<type>(<scope>): <subject>

<body>

<footer>
```

### Types
- **feat**: New feature
- **fix**: Bug fix
- **docs**: Documentation changes
- **style**: Code style changes (formatting, etc.)
- **refactor**: Code refactoring
- **test**: Adding or updating tests
- **chore**: Maintenance tasks

### Examples

```
feat(pages): add DashboardPage object

Implemented page object for dashboard with navigation methods

Closes #123
```

```
fix(browser): resolve thread safety issue in BrowserManager

Updated BrowserManager to properly use ThreadLocal for parallel execution
```

## 🔄 Pull Request Process

### Before Creating PR

- [ ] Code follows style guidelines
- [ ] All tests pass locally
- [ ] New tests added for new features
- [ ] Documentation updated
- [ ] Commit messages are clear
- [ ] Branch is up to date with main

### PR Checklist

```markdown
## Description
Brief description of changes

## Type of Change
- [ ] Bug fix
- [ ] New feature
- [ ] Documentation update
- [ ] Refactoring

## Testing
- [ ] All tests pass
- [ ] New tests added
- [ ] Manual testing completed

## Screenshots (if applicable)
Add screenshots of UI changes or test results
```

### Review Process

1. **Submit PR** with clear description
2. **Wait for review** from maintainers
3. **Address feedback** promptly
4. **Update PR** as needed
5. **Merge** once approved

## 🐛 Reporting Bugs

### Bug Report Template

```markdown
**Describe the bug**
Clear description of what the bug is

**To Reproduce**
Steps to reproduce:
1. Go to '...'
2. Click on '....'
3. See error

**Expected behavior**
What you expected to happen

**Screenshots**
If applicable, add screenshots

**Environment:**
- OS: [e.g. macOS, Windows, Linux]
- Java version: [e.g. 11]
- Browser: [e.g. chromium, firefox]

**Additional context**
Any other relevant information
```

## 💡 Suggesting Enhancements

### Enhancement Template

```markdown
**Is your feature request related to a problem?**
Clear description of the problem

**Describe the solution you'd like**
Clear description of what you want to happen

**Describe alternatives you've considered**
Alternative solutions or features

**Additional context**
Any other context or screenshots
```

## 📂 Project Structure

```
ta-framework-java-presta/
├── src/main/java/          # Framework code
│   ├── config/             # Configuration management
│   ├── pages/              # Page objects
│   ├── utils/              # Utility classes
│   └── listeners/          # Test listeners
├── src/test/java/          # Test code
│   ├── base/               # Base test classes
│   └── tests/              # Test classes
└── src/test/resources/     # Test resources
```

## 🎓 Learning Resources

- [Playwright Java Documentation](https://playwright.dev/java/)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Allure Documentation](https://docs.qameta.io/allure/)
- [Page Object Model Pattern](https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/)

## ❓ Questions?

- Open an issue with the `question` label
- Check existing issues and documentation
- Reach out to maintainers

## 🙏 Recognition

Contributors will be recognized in the project README. Thank you for your contributions!

