package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.RegisterPage;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@Tag("ui")
public class RegisterTest extends BaseUiTest {
    @Test
    @DisplayName("UI_REG_01 - Đăng ký đúng dữ liệu")
    public void testRegisterSuccess() {
        RegisterPage page = new RegisterPage(driver, baseUrl);
        page.open();
        page.register("QA Khang", "0912345678", newEmail(), "Khach123!", "Khach123!");

        assertEquals("Đăng ký thành công, bạn có thể đăng nhập.", page.success());
    }

    @Test
    @DisplayName("UI_REG_02 - Mật khẩu thiếu chữ hoa")
    public void testRegisterWeakPassword() {
        RegisterPage page = new RegisterPage(driver, baseUrl);
        page.open();
        page.register("QA Khang", "0912345678", newEmail(), "khach123!", "khach123!");

        assertEquals("Mật khẩu phải từ 8-32 ký tự, có chữ hoa, chữ thường, số và ký tự đặc biệt !@#$%^&*.",
                page.error());
    }

    @Test
    @DisplayName("UI_REG_03 - Xác nhận mật khẩu không khớp")
    public void testRegisterConfirmationMismatch() {
        RegisterPage page = new RegisterPage(driver, baseUrl);
        page.open();
        page.register("QA Khang", "0912345678", newEmail(), "Khach123!", "Khach123@");

        assertEquals("Mật khẩu nhập lại không khớp.", page.error());
    }

    @Test
    @DisplayName("UI_REG_04 - Email đã đăng ký")
    public void testRegisterDuplicateEmail() {
        String email = newEmail();
        RegisterPage page = new RegisterPage(driver, baseUrl);
        page.open();
        page.register("QA Khang", "0912345678", email, "Khach123!", "Khach123!");
        assertEquals("Đăng ký thành công, bạn có thể đăng nhập.", page.success());

        page.open();
        page.register("QA Khang", "0912345678", email, "Khach123!", "Khach123!");
        assertEquals("Email đã tồn tại.", page.error());
    }
}
