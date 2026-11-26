package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@Tag("ui")
public class LoginTest extends BaseUiTest {
    @Test
    @DisplayName("UI_LOGIN_01 - Khách vừa đăng ký đăng nhập thành công")
    public void testLoginSuccess() {
        String email = newEmail();
        String password = "Khach123!";
        RegisterPage registerPage = new RegisterPage(driver, baseUrl);
        registerPage.open();
        registerPage.register("QA Khang", "0912345678", email, password, password);
        assertEquals("Đăng ký thành công, bạn có thể đăng nhập.", registerPage.success());

        LoginPage loginPage = new LoginPage(driver, baseUrl);
        loginPage.open();
        loginPage.login(email, password);

        loginPage.waitForPath("/home");
        assertEquals(baseUrl + "/home", loginPage.currentUrl());
    }

    @Test
    @DisplayName("UI_LOGIN_02 - Tài khoản có thật nhưng mật khẩu sai")
    public void testLoginWrongPassword() {
        String email = newEmail();
        RegisterPage registerPage = new RegisterPage(driver, baseUrl);
        registerPage.open();
        registerPage.register("QA Khang", "0912345678", email, "Khach123!", "Khach123!");
        assertEquals("Đăng ký thành công, bạn có thể đăng nhập.", registerPage.success());

        LoginPage loginPage = new LoginPage(driver, baseUrl);
        loginPage.open();
        loginPage.login(email, "Khach123@");

        assertEquals("Mật khẩu không đúng hoặc tài khoản đang bị khóa.", loginPage.error());
    }

    @Test
    @DisplayName("UI_LOGIN_03 - Email chưa đăng ký")
    public void testLoginUnknownEmail() {
        LoginPage loginPage = new LoginPage(driver, baseUrl);
        loginPage.open();
        loginPage.login(newEmail(), "Khach123!");

        assertEquals("Email này chưa có trong hệ thống.", loginPage.error());
    }
}
