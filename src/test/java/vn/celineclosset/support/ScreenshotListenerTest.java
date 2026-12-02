package vn.celineclosset.support;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.poly.sof309.ui.listeners.ScreenshotListener;
import com.poly.sof309.ui.tests.BaseUiTest;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;
import org.openqa.selenium.*;
import org.testng.ITestNGMethod;
import org.testng.ITestResult;

import java.nio.file.*;

/** Test riêng cơ chế lưu ảnh; không thay thế việc chạy Chrome trên web thật. */
public class ScreenshotListenerTest {
    @TempDir Path folder;
    private String oldFolder;
    private ITestResult result;
    private WebDriver driver;
    private final byte[] png =
            java.util.Base64.getDecoder()
                    .decode(
                            "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+a5i8AAAAASUVORK5CYII=");

    @BeforeEach
    public void setUp() {
        oldFolder = System.getProperty("screenshotsDir");
        System.setProperty("screenshotsDir", folder.toString());
        driver = mock(WebDriver.class, withSettings().extraInterfaces(TakesScreenshot.class));
        when(((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES)).thenReturn(png);
        BaseUiTest uiTest = mock(BaseUiTest.class);
        when(uiTest.getDriver()).thenReturn(driver);
        ITestNGMethod method = mock(ITestNGMethod.class);
        when(method.getMethodName()).thenReturn("testAnhLoi");
        result = mock(ITestResult.class);
        when(result.getInstance()).thenReturn(uiTest);
        when(result.getMethod()).thenReturn(method);
    }

    @AfterEach
    public void tearDown() {
        if (oldFolder == null) System.clearProperty("screenshotsDir");
        else System.setProperty("screenshotsDir", oldFolder);
    }

    @Test
    @DisplayName("SUP_01 - Test fail tạo file PNG từ WebDriver")
    public void testLuuAnhKhiFailure() throws Exception {
        new ScreenshotListener().onTestFailure(result);
        try (var files = Files.list(folder)) {
            Path file = files.findFirst().orElseThrow();
            assertArrayEquals(png, Files.readAllBytes(file));
        }
    }

    @Test
    @DisplayName("SUP_02 - Lỗi chụp ảnh không che AssertionError ban đầu")
    public void testGiuLoiGoc() {
        AssertionError original = new AssertionError("Kết quả không khớp");
        when(result.getThrowable()).thenReturn(original);
        when(((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES))
                .thenThrow(
                        new WebDriverException(
                                "SUP_02: lỗi camera được mô phỏng để kiểm tra giữ lỗi gốc"));
        assertDoesNotThrow(() -> new ScreenshotListener().onTestFailure(result));
        assertEquals(1, original.getSuppressed().length);
    }

    @Test
    @DisplayName("SUP_03 - Lỗi backend không cố chụp ảnh trình duyệt")
    public void testBackendKhongCoBrowser() throws Exception {
        when(result.getInstance()).thenReturn(new Object());
        new ScreenshotListener().onTestFailure(result);
        try (var files = Files.list(folder)) {
            assertEquals(0, files.count());
        }
    }
}
