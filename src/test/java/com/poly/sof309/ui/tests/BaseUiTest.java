package com.poly.sof309.ui.tests;

import java.time.Duration;
import java.util.UUID;
import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;

public abstract class BaseUiTest {
    protected WebDriver driver;
    protected String baseUrl;

    @BeforeClass(alwaysRun = true)
    public void setUpBrowser() {
        baseUrl = System.getProperty("baseUrl", "http://localhost:8080/celine-closset-web")
                .replaceAll("/+$", "");
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new");
        }
        String binary = System.getProperty("chromeBinary");
        if (binary != null && !binary.isBlank()) {
            options.setBinary(binary);
        }
        options.addArguments("--window-size=1440,1000");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    public WebDriver getDriver() {
        return driver;
    }

    protected String newEmail() {
        return "qa_" + UUID.randomUUID().toString().replace("-", "") + "@example.com";
    }
}
