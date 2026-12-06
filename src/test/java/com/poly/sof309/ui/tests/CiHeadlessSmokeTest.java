package com.poly.sof309.ui.tests;

import static org.testng.Assert.*;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;
import org.testng.annotations.*;

/**
 * Tuần 5 - Kịch bản Selenium Chrome Headless độc lập cho GitHub Actions (ubuntu-latest).
 * Không phụ thuộc SQL Server / Tomcat trên CI và không chỉnh sửa mã nguồn web (src/main/).
 * Minh họa đầy đủ kỹ thuật TestNG SOF309: @Parameters, @Optional, priority, @DataProvider,
 * Test Groups (ci-headless, smoke, regression), dependsOnMethods, WebDriverWait và chụp ảnh minh chứng.
 */
public class CiHeadlessSmokeTest extends BaseUiTest {
    private static final String PROJECT_NAME = "Celine Closet";
    private static final String PROJECT_SLUG = "celine_closet";
    private static final String EXPECTED_TITLE = "Đăng nhập | Celine Closet";
    private static final String USER_FIELD = "email";
    private static final String ADMIN_USER = "admin@celineclosset.vn";
    private static final String ADMIN_PASS = "Admin@123";
    private static final String LOCKED_USER = "locked@celineclosset.vn";
    private static final String WRONG_MSG = "Mật khẩu không đúng hoặc tài khoản đang bị khóa.";
    private static final String LOCKED_MSG = "Mật khẩu không đúng hoặc tài khoản đang bị khóa.";
    private static final String CRUD_ENTITY = "Danh mục sản phẩm";

    private HttpServer server;
    private String ciBaseUrl;

    @BeforeClass(alwaysRun = true)
    public void startCiFixtureServer() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/login", this::handleLogin);
        server.createContext("/dashboard", this::handleDashboard);
        server.createContext("/crud", this::handleCrud);
        server.start();
        ciBaseUrl = "http://127.0.0.1:" + server.getAddress().getPort();
    }

    @AfterClass(alwaysRun = true)
    public void stopCiFixtureServer() {
        if (server != null) {
            server.stop(0);
        }
    }

    @Parameters({"projectName", "expectedTitle"})
    @Test(
            priority = 1,
            groups = {"ci-headless", "smoke"},
            description = "CI_01 - Chrome Headless tải form đăng nhập và kiểm tra @Parameters/@Optional")
    public void testCiLoginPageTitle(
            @Optional(PROJECT_NAME) String projectName,
            @Optional(EXPECTED_TITLE) String expectedTitle) throws Exception {
        driver.get(ciBaseUrl + "/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
        assertEquals(driver.getTitle(), expectedTitle, "Tiêu đề trang phải khớp cấu hình suite");
        assertTrue(heading.getText().contains(projectName), "Heading phải hiển thị đúng tên dự án");
        saveProofScreenshot("ci_headless_pass_" + PROJECT_SLUG);
    }

    @DataProvider(name = "ciLoginCases")
    public Object[][] ciLoginCases() {
        return new Object[][] {
            {"CI_LOGIN_01", ADMIN_USER, ADMIN_PASS, true, "/dashboard"},
            {"CI_LOGIN_02", ADMIN_USER, "WrongPass123!", false, WRONG_MSG},
            {"CI_LOGIN_03", LOCKED_USER, ADMIN_PASS, false, LOCKED_MSG}
        };
    }

    @Test(
            priority = 2,
            dataProvider = "ciLoginCases",
            groups = {"ci-headless", "smoke"},
            description = "CI_02 - Data-Driven đăng nhập đúng/sai/khóa trên Chrome Headless")
    public void testLoginDataDrivenHeadless(
            String id, String account, String password, boolean expectedSuccess, String expected) {
        driver.get(ciBaseUrl + "/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement userInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(USER_FIELD)));
        WebElement passInput = driver.findElement(By.name("password"));
        userInput.clear();
        userInput.sendKeys(account);
        passInput.clear();
        passInput.sendKeys(password);
        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("form button[type='submit']"))).click();

        if (expectedSuccess) {
            wait.until(ExpectedConditions.urlContains(expected));
            WebElement welcome = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("welcome-banner")));
            assertTrue(welcome.getText().contains(ADMIN_USER), id + ": phải hiển thị phiên quản trị");
        } else {
            WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("error-msg")));
            assertTrue(alert.getText().contains(expected), id + ": thông báo lỗi phải khớp nghiệp vụ");
        }
    }

    @Test(
            priority = 3,
            dependsOnMethods = "testCiLoginPageTitle",
            groups = {"ci-headless", "regression"},
            description = "CI_03 - Kiểm thử CRUD DOM (Thêm -> Đọc -> Xóa) trên Chrome Headless")
    public void testCrudDomHeadless() {
        driver.get(ciBaseUrl + "/crud");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        String itemName = "QA_CI_W5_" + PROJECT_SLUG;

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("item-name")));
        input.clear();
        input.sendKeys(itemName);
        wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-add"))).click();

        By rowLocator = By.xpath("//table[@id='crud-table']/tbody/tr[td[text()='" + itemName + "']]");
        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(rowLocator));
        assertTrue(row.isDisplayed(), "Bản ghi vừa thêm phải xuất hiện trong bảng");

        row.findElement(By.cssSelector("button.btn-delete")).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(rowLocator));
        assertTrue(driver.findElements(rowLocator).isEmpty(), "Bản ghi sau khi xóa không còn trong bảng");
    }

    @Test(
            priority = 4,
            groups = {"ci-headless", "regression"},
            description = "CI_04 - Kiểm tra ràng buộc HTML5 required trên trường mật khẩu")
    public void testHtml5RequiredValidation() {
        driver.get(ciBaseUrl + "/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement passInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
        Object valid = ((JavascriptExecutor) driver).executeScript("return arguments[0].checkValidity();", passInput);
        assertEquals(valid, Boolean.FALSE, "Trường mật khẩu để trống phải bị HTML5 báo không hợp lệ");
    }

    private void saveProofScreenshot(String baseName) throws IOException {
        if (!(driver instanceof TakesScreenshot camera)) return;
        Path folder = Path.of(System.getProperty("screenshotsDir", "screenshots"));
        Files.createDirectories(folder);
        Path file = folder.resolve(baseName + ".png");
        Files.write(file, camera.getScreenshotAs(OutputType.BYTES));
        Reporter.log("Ảnh minh chứng CI Headless: " + file.toAbsolutePath(), true);
    }

    private void handleLogin(HttpExchange exchange) throws IOException {
        if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            Map<String, String> form = parseForm(body);
            String user = form.getOrDefault(USER_FIELD, "").trim();
            String pass = form.getOrDefault("password", "");
            if (ADMIN_USER.equals(user) && ADMIN_PASS.equals(pass)) {
                exchange.getResponseHeaders().add("Location", "/dashboard");
                exchange.sendResponseHeaders(302, -1);
                exchange.close();
                return;
            }
            String error = LOCKED_USER.equals(user) ? LOCKED_MSG : WRONG_MSG;
            sendHtml(exchange, buildLoginHtml(error));
            return;
        }
        sendHtml(exchange, buildLoginHtml(null));
    }

    private void handleDashboard(HttpExchange exchange) throws IOException {
        String html = "<!DOCTYPE html><html lang='vi'><head><meta charset='UTF-8'><title>Dashboard | "
                + PROJECT_NAME + "</title></head><body><h1>" + PROJECT_NAME + " Dashboard</h1>"
                + "<div id='welcome-banner'>Xin chào " + ADMIN_USER + "</div></body></html>";
        sendHtml(exchange, html);
    }

    private void handleCrud(HttpExchange exchange) throws IOException {
        String html = "<!DOCTYPE html><html lang='vi'><head><meta charset='UTF-8'><title>CRUD | "
                + PROJECT_NAME + "</title></head><body><h1>Quản lý " + CRUD_ENTITY + "</h1>"
                + "<input id='item-name' type='text' placeholder='Nhập tên mục mới'/>"
                + "<button id='btn-add' type='button'>Thêm mới</button>"
                + "<table id='crud-table' border='1'><thead><tr><th>Tên</th><th>Thao tác</th></tr></thead>"
                + "<tbody></tbody></table>"
                + "<script>"
                + "document.getElementById('btn-add').addEventListener('click', function() {"
                + "  var val = document.getElementById('item-name').value.trim();"
                + "  if (!val) return;"
                + "  var tr = document.createElement('tr');"
                + "  var tdName = document.createElement('td'); tdName.textContent = val;"
                + "  var tdAct = document.createElement('td');"
                + "  var btn = document.createElement('button'); btn.className='btn-delete'; btn.textContent='Xóa';"
                + "  btn.onclick = function(){ tr.remove(); };"
                + "  tdAct.appendChild(btn); tr.appendChild(tdName); tr.appendChild(tdAct);"
                + "  document.querySelector('#crud-table tbody').appendChild(tr);"
                + "  document.getElementById('item-name').value = '';"
                + "});"
                + "</script></body></html>";
        sendHtml(exchange, html);
    }

    private String buildLoginHtml(String error) {
        String errBlock = error == null ? "" : "<div id='error-msg' class='alert alert-error' role='alert'>" + error + "</div>";
        return "<!DOCTYPE html><html lang='vi'><head><meta charset='UTF-8'><title>" + EXPECTED_TITLE + "</title></head>"
                + "<body style='font-family:sans-serif;padding:24px;'><h1>" + PROJECT_NAME + " - CI Headless Smoke</h1>"
                + errBlock
                + "<form id='login-form' method='post' action='/login'>"
                + "<input name='" + USER_FIELD + "' required placeholder='Tài khoản'/>"
                + "<input name='password' type='password' required placeholder='Mật khẩu'/>"
                + "<button type='submit'>Đăng nhập</button>"
                + "</form></body></html>";
    }

    private static Map<String, String> parseForm(String body) {
        Map<String, String> map = new HashMap<>();
        if (body == null || body.isBlank()) return map;
        for (String pair : body.split("&")) {
            int idx = pair.indexOf('=');
            if (idx > 0) {
                String k = URLDecoder.decode(pair.substring(0, idx), StandardCharsets.UTF_8);
                String v = URLDecoder.decode(pair.substring(idx + 1), StandardCharsets.UTF_8);
                map.put(k, v);
            }
        }
        return map;
    }

    private static void sendHtml(HttpExchange exchange, String html) throws IOException {
        byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        exchange.sendResponseHeaders(200, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}
