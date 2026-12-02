package com.poly.sof309.ui.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;
import org.testng.annotations.*;

import java.time.Duration;
import java.util.*;

public abstract class BaseUiTest {
    protected WebDriver driver;
    protected String baseUrl;

    @BeforeClass(alwaysRun = true)
    public void setUpBrowser() {
        baseUrl =
                System.getProperty("baseUrl", "http://localhost:8080/celine-closset-web")
                        .replaceAll("/+$", "");
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-features=PasswordLeakDetection");
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            options.addArguments("--headless=new", "--window-size=1440,1000");
        } else {
            options.addArguments("--start-maximized");
        }
        if (Boolean.parseBoolean(System.getenv("CI"))) {
            options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        }
        String binary = System.getProperty("chromeBinary");
        if (binary != null && !binary.isBlank()) options.setBinary(binary);
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
        if (!Boolean.parseBoolean(System.getProperty("headless", "false")))
            driver.manage().window().maximize();
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) driver.quit();
    }

    public WebDriver getDriver() {
        return driver;
    }

    protected String newEmail() {
        return "qa_" + UUID.randomUUID().toString().replace("-", "") + "@example.com";
    }

    protected String newUsername() {
        return "qa_" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
    }

    protected String newPhone() {
        return String.format(Locale.ROOT, "09%08d", new Random().nextInt(100000000));
    }
}
