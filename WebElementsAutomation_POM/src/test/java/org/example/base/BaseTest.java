package org.example.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class BaseTest {

    private static final ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    protected WebDriver getDriver() {
        return driverThread.get();
    }

    @BeforeClass(alwaysRun = true)
    public void setupBrowser() {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        WebDriver driver;
        if (browser.equals("edge")) {
            EdgeOptions edgeOptions = new EdgeOptions();
            if (headless) {
                edgeOptions.addArguments("--headless=new", "--window-size=1920,1080");
            }
            driver = new EdgeDriver(edgeOptions);
        } else {
            ChromeOptions chromeOptions = new ChromeOptions();
            if (headless) {
                chromeOptions.addArguments("--headless=new", "--window-size=1920,1080");
            }
            driver = new ChromeDriver(chromeOptions);
        }

        if (!headless) {
            driver.manage().window().maximize();
        }

        driverThread.set(driver);
        getDriver().get(resolvePracticePageUrl());
    }

    private String resolvePracticePageUrl() {
        String customUrl = System.getProperty("app.url");
        if (customUrl != null && !customUrl.isBlank()) {
            return customUrl;
        }

        Path resourcePath = Paths.get("src", "main", "resources", "index.html");
        if (Files.exists(resourcePath)) {
            return resourcePath.toAbsolutePath().toUri().toString();
        }

        Path rootPath = Paths.get("index.html");
        if (Files.exists(rootPath)) {
            return rootPath.toAbsolutePath().toUri().toString();
        }

        throw new IllegalStateException(
            "index.html not found! Place index.html in 'src/main/resources/' or the project root."
        );
    }

    @AfterClass(alwaysRun = true)
    public void tearDownBrowser() {
        try {
            if (getDriver() != null) {
                getDriver().quit();
            }
        } finally {
            driverThread.remove();
        }
    }
}
