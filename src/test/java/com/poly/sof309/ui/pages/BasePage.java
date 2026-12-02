package com.poly.sof309.ui.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final String baseUrl;

    protected BasePage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.baseUrl = baseUrl.replaceAll("/+$", "");
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    protected void fill(By locator, String value) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        pauseForDemo();
        input.clear();
        input.sendKeys(value);
    }

    protected void click(By locator) {
        pauseForDemo();
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    private void pauseForDemo() {
        long milliseconds = Long.getLong("stepDelayMs", 0L);
        if (milliseconds <= 0) return;
        try {
            Thread.sleep(Math.min(milliseconds, 2000));
        } catch (InterruptedException error) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Đã dừng trình diễn", error);
        }
    }

    protected String text(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }
}
