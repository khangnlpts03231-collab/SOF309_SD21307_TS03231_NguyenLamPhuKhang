package com.poly.sof309.ui.tests;

import static org.testng.Assert.*;

import com.poly.sof309.ui.pages.*;

import org.testng.annotations.*;

public class LoginTest extends BaseUiTest {
    @DataProvider(name = "taiKhoan", parallel = false)
    public Object[][] taiKhoan() {
        return new Object[][] {
            {
                "ADMIN",
                System.getenv().getOrDefault("CELINE_ADMIN_EMAIL", "admin@celineclosset.vn"),
                System.getenv().getOrDefault("CELINE_ADMIN_PASSWORD", "Admin@123"),
                "/admin/dashboard"
            },
            {"CUSTOMER", "customer@demo.vn", "Customer@123", "/home"},
            {"STAFF", "staff@celineclosset.vn", "Staff@123", "/admin/orders"},
            {"DELIVERY", "staff2@celineclosset.vn", "Delivery@123", "/admin/order-tracking"}
        };
    }

    @Test(
            dataProvider = "taiKhoan",
            groups = {"frontend", "smoke"},
            description = "W4_UI_ROLE - Đăng nhập 4 vai trò và kiểm tra trang chuyển")
    public void testDangNhapTheoVaiTro(String role, String email, String password, String path) {
        driver.manage().deleteAllCookies();
        LoginPage page = new LoginPage(driver, baseUrl);
        page.open();
        page.login(email, password);
        page.waitForPath(path);
        assertEquals(page.currentUrl(), baseUrl + path, role + " phải vào đúng trang");
    }

    @Test(
            groups = {"frontend", "regression"},
            description = "UI_LOGIN_01 - Khách vừa đăng ký đăng nhập thành công")
    public void testLoginSuccess() {
        driver.manage().deleteAllCookies();
        String email = newEmail();
        String password = "Khach123!";
        RegisterPage registerPage = new RegisterPage(driver, baseUrl);
        registerPage.open();
        registerPage.register("QA Khang", "0912345678", email, password, password);
        assertEquals(registerPage.success(), "Đăng ký thành công, bạn có thể đăng nhập.");

        LoginPage loginPage = new LoginPage(driver, baseUrl);
        loginPage.open();
        loginPage.login(email, password);

        loginPage.waitForPath("/home");
        assertEquals(loginPage.currentUrl(), baseUrl + "/home");
    }

    @Test(
            groups = {"frontend", "regression"},
            description = "UI_LOGIN_02 - Tài khoản có thật nhưng mật khẩu sai")
    public void testLoginWrongPassword() {
        driver.manage().deleteAllCookies();
        String email = newEmail();
        RegisterPage registerPage = new RegisterPage(driver, baseUrl);
        registerPage.open();
        registerPage.register("QA Khang", "0912345678", email, "Khach123!", "Khach123!");
        assertEquals(registerPage.success(), "Đăng ký thành công, bạn có thể đăng nhập.");

        LoginPage loginPage = new LoginPage(driver, baseUrl);
        loginPage.open();
        loginPage.login(email, "Khach123@");

        assertEquals(loginPage.error(), "Mật khẩu không đúng hoặc tài khoản đang bị khóa.");
    }

    @Test(
            groups = {"frontend", "regression"},
            description = "UI_LOGIN_03 - Email chưa đăng ký")
    public void testLoginUnknownEmail() {
        driver.manage().deleteAllCookies();
        LoginPage loginPage = new LoginPage(driver, baseUrl);
        loginPage.open();
        loginPage.login(newEmail(), "Khach123!");

        assertEquals(loginPage.error(), "Email này chưa có trong hệ thống.");
    }
}
