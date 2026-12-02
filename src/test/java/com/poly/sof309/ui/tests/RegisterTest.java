package com.poly.sof309.ui.tests;

import static org.testng.Assert.*;

import com.poly.sof309.ui.pages.RegisterPage;

import org.testng.annotations.*;

public class RegisterTest extends BaseUiTest {
    @Test(
            groups = {"frontend", "regression"},
            description = "W4_UI_HTML - HTML chặn số điện thoại 9 chữ số trước khi gửi")
    public void testHtmlChanSoDienThoaiNgan() {
        driver.get(baseUrl + "/register");
        org.openqa.selenium.WebElement phone =
                driver.findElement(org.openqa.selenium.By.name("soDienThoai"));
        phone.sendKeys("091234567");
        Object valid =
                ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("return arguments[0].checkValidity();", phone);
        assertEquals(valid, Boolean.FALSE, "Trình duyệt phải nhận ra dữ liệu không hợp lệ");
    }

    @Test(
            groups = {"frontend", "regression"},
            description = "UI_REG_01 - Đăng ký đúng dữ liệu")
    public void testRegisterSuccess() {
        RegisterPage page = new RegisterPage(driver, baseUrl);
        page.open();
        page.register("QA Khang", "0912345678", newEmail(), "Khach123!", "Khach123!");

        assertEquals(page.success(), "Đăng ký thành công, bạn có thể đăng nhập.");
    }

    @Test(
            groups = {"frontend", "regression"},
            description = "UI_REG_02 - Mật khẩu thiếu chữ hoa")
    public void testRegisterWeakPassword() {
        RegisterPage page = new RegisterPage(driver, baseUrl);
        page.open();
        page.register("QA Khang", "0912345678", newEmail(), "khach123!", "khach123!");

        assertEquals(
                page.error(),
                "Mật khẩu phải từ 8-32 ký tự, có chữ hoa, chữ thường, số và ký tự đặc biệt"
                    + " !@#$%^&*.");
    }

    @Test(
            groups = {"frontend", "regression"},
            description = "UI_REG_03 - Xác nhận mật khẩu không khớp")
    public void testRegisterConfirmationMismatch() {
        RegisterPage page = new RegisterPage(driver, baseUrl);
        page.open();
        page.register("QA Khang", "0912345678", newEmail(), "Khach123!", "Khach123@");

        assertEquals(page.error(), "Mật khẩu nhập lại không khớp.");
    }

    @Test(
            groups = {"frontend", "regression"},
            description = "UI_REG_04 - Email đã đăng ký")
    public void testRegisterDuplicateEmail() {
        String email = newEmail();
        RegisterPage page = new RegisterPage(driver, baseUrl);
        page.open();
        page.register("QA Khang", "0912345678", email, "Khach123!", "Khach123!");
        assertEquals(page.success(), "Đăng ký thành công, bạn có thể đăng nhập.");

        page.open();
        page.register("QA Khang", "0912345678", email, "Khach123!", "Khach123!");
        assertEquals(page.error(), "Email đã tồn tại.");
    }
}
