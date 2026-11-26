package com.poly.sof309.ui.tests;

import com.poly.sof309.ui.pages.*;
import java.util.UUID;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

@Tag("ui")
public class CrudTest extends BaseUiTest {
    @Test
    @DisplayName("UI_CRUD_01 - Admin thêm, đọc, sửa, ẩn, hiện và xóa danh mục thử")
    public void testCategoryCrud() throws Exception {
        String email = System.getenv().getOrDefault("CELINE_ADMIN_EMAIL", "admin@celineclosset.vn");
        String password = System.getenv().getOrDefault("CELINE_ADMIN_PASSWORD", "Admin@123");
        LoginPage loginPage = new LoginPage(driver, baseUrl);
        loginPage.open();
        loginPage.login(email, password);
        loginPage.waitForPath("/admin/dashboard");

        String name = "QA_W3_" + UUID.randomUUID().toString().replace("-", "");
        String updatedName = name + "_B";
        CategoryPage page = new CategoryPage(driver, baseUrl);
        page.open();
        try {
            page.save(name, "Danh mục Selenium tuần 3", true);
            assertTrue(page.hasCategory(name), "Danh mục mới phải xuất hiện");
            page.open();
            assertEquals("Hiện", page.statusOf(name));

            page.edit(name);
            page.save(updatedName, "Đã sửa bằng Selenium", true);
            assertTrue(page.hasCategory(updatedName), "Tên mới phải xuất hiện");
            assertFalse(page.hasCategory(name), "Tên cũ phải được thay thế");

            page.toggleStatus(updatedName);
            assertEquals("Ẩn", page.statusOf(updatedName));
            page.toggleStatus(updatedName);
            assertEquals("Hiện", page.statusOf(updatedName));

            page.delete(updatedName);
            page.open();
            assertFalse(page.hasCategory(updatedName), "Danh mục đã xóa phải biến mất");
        } catch (Exception | AssertionError error) {
            // Dọn đúng hai tên ngẫu nhiên do ca này tạo và giữ lỗi gốc.
            try {
                page.open();
                if (page.hasCategory(name)) {
                    page.delete(name);
                }
                if (page.hasCategory(updatedName)) {
                    page.delete(updatedName);
                }
            } catch (Exception cleanupError) {
                error.addSuppressed(cleanupError);
            }
            throw error;
        }
    }
}
