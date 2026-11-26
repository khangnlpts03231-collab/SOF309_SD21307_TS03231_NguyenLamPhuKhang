package com.poly.sof309.ui.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegisterPage extends BasePage {
    private final By nameInput = By.name("hoTen");
    private final By phoneInput = By.name("soDienThoai");
    private final By emailInput = By.cssSelector("form.register-card input[name='email']");
    private final By passwordInput = By.id("registerPassword");
    private final By confirmationInput = By.id("confirmPassword");
    private final By submitButton = By.cssSelector("form.register-card button[type='submit']");
    private final By errorMessage = By.cssSelector("form.register-card .alert.error");
    private final By successMessage = By.cssSelector("form.auth-card .alert.success");

    public RegisterPage(WebDriver driver, String baseUrl) {
        super(driver, baseUrl);
    }

    public void open() {
        driver.get(baseUrl + "/register");
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
    }

    public void register(String name, String phone, String email,
                         String password, String confirmation) {
        fill(nameInput, name);
        fill(phoneInput, phone);
        fill(emailInput, email);
        fill(passwordInput, password);
        fill(confirmationInput, confirmation);
        click(submitButton);
    }

    public String error() {
        return text(errorMessage);
    }

    public String success() {
        return text(successMessage);
    }
}
