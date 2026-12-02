package com.poly.sof309.ui.listeners;

import com.poly.sof309.ui.tests.BaseUiTest;

import org.openqa.selenium.*;
import org.testng.*;

import java.nio.file.*;
import java.util.UUID;

public class ScreenshotListener implements ITestListener, IConfigurationListener {
    @Override
    public void onTestFailure(ITestResult result) {
        chupAnh(result);
    }

    @Override
    public void onConfigurationFailure(ITestResult result) {
        chupAnh(result);
    }

    private void chupAnh(ITestResult result) {
        if (!(result.getInstance() instanceof BaseUiTest test)) return;
        WebDriver driver = test.getDriver();
        if (!(driver instanceof TakesScreenshot camera)) return;
        try {
            Path folder = Path.of(System.getProperty("screenshotsDir", "screenshots"));
            Files.createDirectories(folder);
            String name = result.getMethod().getMethodName().replaceAll("[^a-zA-Z0-9_-]", "_");
            Path file = folder.resolve(name + "_" + UUID.randomUUID() + ".png");
            Files.write(file, camera.getScreenshotAs(OutputType.BYTES));
            Reporter.log("Ảnh lỗi: " + file.toAbsolutePath(), true);
        } catch (Exception error) {
            if (result.getThrowable() != null) result.getThrowable().addSuppressed(error);
            Reporter.log("Không chụp được ảnh: " + error.getMessage(), true);
        }
    }
}
