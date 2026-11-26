package com.poly.sof309.ui.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    private final By emailInput = By.cssSelector("form.auth-card input[name='email']");
    private final By passwordInput = By.id("loginPassword");
    private final By submitButton = By.cssSelector("form.auth-card button[type='submit']");
    private final By errorMessage = By.cssSelector("form.auth-card .alert.error");

    public LoginPage(WebDriver driver, String baseUrl) {
        super(driver, baseUrl);
    }

    public void open() {
        driver.get(baseUrl + "/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
    }

    public void login(String email, String password) {
        fill(emailInput, email);
        fill(passwordInput, password);
        click(submitButton);
    }

    public String error() {
        return text(errorMessage);
    }

    public void waitForPath(String path) {
        wait.until(ExpectedConditions.urlToBe(baseUrl + path));
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }
}
