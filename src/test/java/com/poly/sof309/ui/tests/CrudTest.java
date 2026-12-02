package com.poly.sof309.ui.tests;

import static org.testng.Assert.*;

import com.poly.sof309.ui.pages.*;

import org.testng.annotations.*;

public class CrudTest extends BaseUiTest {
    private CategoryPage page;
    private final String name = "QA_W4_" + java.util.UUID.randomUUID().toString().replace("-", "");
    private final String updatedName = name + "_B";

    @BeforeClass(alwaysRun = true)
    public void dangNhapAdmin() {
        LoginPage login = new LoginPage(driver, baseUrl);
        login.open();
        login.login(
                System.getenv().getOrDefault("CELINE_ADMIN_EMAIL", "admin@celineclosset.vn"),
                System.getenv().getOrDefault("CELINE_ADMIN_PASSWORD", "Admin@123"));
        login.waitForPath("/admin/dashboard");
        page = new CategoryPage(driver, baseUrl);
        page.open();
    }

    @Test(
            groups = {"frontend", "smoke"},
            description = "W4_CRUD_01 - Thêm danh mục mới")
    public void testThemDanhMuc() {
        page.save(name, "Danh mục Selenium tuần 4", true);
        assertTrue(page.hasCategory(name), "Danh mục mới phải xuất hiện");
    }

    @Test(
            dependsOnMethods = "testThemDanhMuc",
            groups = {"frontend", "smoke"},
            description = "W4_CRUD_02 - Tải lại để kiểm tra dữ liệu được lưu")
    public void testDocDanhMuc() {
        page.open();
        assertTrue(page.hasCategory(name));
        assertEquals(page.statusOf(name), "Hiện");
    }

    @Test(
            dependsOnMethods = "testDocDanhMuc",
            groups = {"frontend", "regression"},
            description = "W4_CRUD_03 - Sửa tên và mô tả")
    public void testSuaDanhMuc() {
        page.edit(name);
        page.save(updatedName, "Đã sửa bằng Selenium", true);
        page.open();
        assertTrue(page.hasCategory(updatedName));
        assertFalse(page.hasCategory(name));
    }

    @Test(
            dependsOnMethods = "testSuaDanhMuc",
            groups = {"frontend", "regression"},
            description = "W4_CRUD_04 - Ẩn rồi hiện danh mục")
    public void testAnHienDanhMuc() {
        page.toggleStatus(updatedName);
        assertEquals(page.statusOf(updatedName), "Ẩn");
        page.toggleStatus(updatedName);
        assertEquals(page.statusOf(updatedName), "Hiện");
    }

    @Test(
            dependsOnMethods = "testAnHienDanhMuc",
            groups = {"frontend", "regression"},
            description = "W4_CRUD_05 - Xóa danh mục do test tạo")
    public void testXoaDanhMuc() {
        page.delete(updatedName);
        page.open();
        assertFalse(page.hasCategory(updatedName));
    }

    @AfterClass(alwaysRun = true)
    public void donDanhMucThu() {
        if (page == null || driver == null) return;
        page.open();
        if (page.hasCategory(name)) page.delete(name);
        if (page.hasCategory(updatedName)) page.delete(updatedName);
    }
}
