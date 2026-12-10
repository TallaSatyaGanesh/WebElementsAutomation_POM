# WebElementsAutomation - Page Object Model (POM) Framework

An end-to-end QA automation framework built with **Java 17**, **Selenium WebDriver 4**, **TestNG 7**, and **Maven**, refactored using the **Page Object Model (POM)** design pattern to automate and validate all core web elements.

---

## 🏗️ Project Architecture (Page Object Model)

The framework cleanly separates browser lifecycle management, page locators/actions, and test assertions into four distinct layers:

```text
WebElementsAutomation_POM/
├── pom.xml                                                 # Maven dependencies & Surefire build plugins
├── README.md                                               # Project documentation & audit summary
└── src/
    ├── main/
    │   ├── java/org/example/pages/
    │   │   ├── BasePage.java                               # Shared WebDriver, WebDriverWait, Actions & reusable wrappers
    │   │   └── PracticeLabPage.java                        # Encapsulated By locators & UI action methods (zero assertions)
    │   └── resources/
    │       └── index.html                                  # Self-contained QA Practice Lab HTML webpage
    └── test/
        └── java/org/example/
            ├── base/
            │   └── BaseTest.java                           # ThreadLocal WebDriver setup, dynamic URL resolver & cleanup
            └── tests/
                └── PracticeLabTest.java                    # 9 isolated TestNG @Test methods with assertions (zero locators)
