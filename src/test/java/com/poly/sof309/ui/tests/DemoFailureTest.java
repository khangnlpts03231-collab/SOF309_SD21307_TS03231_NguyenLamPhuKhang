package com.poly.sof309.ui.tests;

import static org.testng.Assert.assertEquals;

import com.poly.sof309.ui.pages.LoginPage;

import org.testng.annotations.Test;

/** Chỉ dùng trình diễn failure/screenshot; không nằm trong suite nghiệm thu. */
public class DemoFailureTest extends BaseUiTest {
    @Test(
            groups = "demo",
            description = "DEMO_01 - Cố ý đặt expected sai để xem test đỏ và ảnh lỗi")
    public void testCoYFailure() {
        new LoginPage(driver, baseUrl).open();
        assertEquals(
                driver.getCurrentUrl(),
                baseUrl + "/duong-dan-co-y-sai",
                "DEMO: trang thực tế là /login, expected được cố ý đặt sai");
    }
}
