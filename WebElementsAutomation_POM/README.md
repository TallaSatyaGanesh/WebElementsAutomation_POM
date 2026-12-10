# WebElementsAutomation - Page Object Model (POM) Framework

Refactored Selenium WebDriver + TestNG automation framework implementing the **Page Object Model (POM)** design pattern while preserving all 10 concurrency, portability, synchronization, and cleanup fixes.

## POM Architecture
```text
WebElementsAutomation_POM/
├── pom.xml
├── src/main/java/org/example/pages/
│   ├── BasePage.java             # Shared WebDriver, WebDriverWait, Actions & reusable wrappers
│   └── PracticeLabPage.java      # All By locators and page action methods (no assertions)
├── src/main/resources/
│   └── index.html                # Bundled QA Practice Lab HTML page
└── src/test/java/org/example/
    ├── base/
    │   └── BaseTest.java         # ThreadLocal WebDriver setup, dynamic URL resolution & @AfterClass cleanup
    └── tests/
        └── PracticeLabTest.java  # 9 isolated TestNG @Test methods with assertions (no By locators)
```

## How to Run
```bash
mvn test
mvn test -Dbrowser=chrome -Dheadless=true
```
