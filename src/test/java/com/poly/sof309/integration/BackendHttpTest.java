package com.poly.sof309.integration;

import static org.testng.Assert.*;

import org.testng.annotations.*;

import java.net.*;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

/** Gọi Tomcat thật qua HTTP, không dùng Mockito và không qua validation HTML. */
public class BackendHttpTest {
    private HttpClient client;
    private String baseUrl;
    private static final String PASSWORD_ERROR =
            "Mật khẩu phải từ 8-32 ký tự, có chữ hoa, chữ thường, số và ký tự đặc biệt !@#$%^&*.";

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        baseUrl =
                System.getProperty("baseUrl", "http://localhost:8080/celine-closset-web")
                        .replaceAll("/+$", "");
        client =
                HttpClient.newBuilder()
                        .cookieHandler(new CookieManager(null, CookiePolicy.ACCEPT_ALL))
                        .connectTimeout(Duration.ofSeconds(15))
                        .followRedirects(HttpClient.Redirect.NEVER)
                        .build();
    }

    private String newEmail() {
        return "qa_w4_" + UUID.randomUUID().toString().replace("-", "") + "@example.com";
    }

    private HttpResponse<String> post(String path, Map<String, String> data) throws Exception {
        String body =
                data.entrySet().stream()
                        .map(
                                e ->
                                        URLEncoder.encode(e.getKey(), StandardCharsets.UTF_8)
                                                + "="
                                                + URLEncoder.encode(
                                                        e.getValue(), StandardCharsets.UTF_8))
                        .collect(Collectors.joining("&"));
        HttpRequest request =
                HttpRequest.newBuilder(URI.create(baseUrl + path))
                        .timeout(Duration.ofSeconds(30))
                        .header("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8")
                        .POST(HttpRequest.BodyPublishers.ofString(body))
                        .build();
        return client.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
    }

    private HttpResponse<String> get(String path) throws Exception {
        return client.send(
                HttpRequest.newBuilder(URI.create(baseUrl + path))
                        .timeout(Duration.ofSeconds(30))
                        .GET()
                        .build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
    }

    private Map<String, String> registration(
            String email, String phone, String password, String confirm) {
        return Map.of(
                "hoTen",
                "QA Khang",
                "email",
                email,
                "soDienThoai",
                phone,
                "password",
                password,
                "confirmPassword",
                confirm);
    }

    private void expectMessage(HttpResponse<String> response, String message) {
        assertEquals(response.statusCode(), 200, "Phải hiển thị form thay vì lỗi server");
        assertTrue(response.body().contains(message), "Không có thông báo mong đợi: " + message);
    }

    private void expectRedirect(HttpResponse<String> response, String path) {
        assertEquals(response.statusCode(), 302);
        String location = response.headers().firstValue("location").orElse("");
        assertEquals(URI.create(baseUrl).resolve(location).toString(), baseUrl + path);
    }

    private void createAccount(String email) throws Exception {
        expectMessage(
                post("/register", registration(email, "0912345678", "Abcd123!", "Abcd123!")),
                "Đăng ký thành công, bạn có thể đăng nhập.");
    }

    @Test(
            groups = {"backend", "smoke"},
            description = "W4_BE_01 - Lưu tài khoản thật, đăng nhập rồi đăng xuất")
    public void testDangKyDangNhapDangXuat() throws Exception {
        String email = newEmail();
        createAccount(email);
        expectRedirect(post("/login", Map.of("email", email, "password", "Abcd123!")), "/home");
        expectRedirect(get("/admin/categories"), "/home");
        expectRedirect(get("/logout"), "/home");
        expectRedirect(get("/admin/categories"), "/login?session=expired");
    }

    @DataProvider(name = "matKhauSai")
    public Object[][] matKhauSai() {
        return new Object[][] {
            {"W4_BE_P01", "Ab1!aaa"}, // 7 ký tự
            {"W4_BE_P02", "abcd123!"}, // thiếu chữ hoa
            {"W4_BE_P03", "ABCD123!"}, // thiếu chữ thường
            {"W4_BE_P04", "Abcdefg!"}, // thiếu số
            {"W4_BE_P05", "Abcd1234"}, // thiếu ký tự đặc biệt
            {"W4_BE_P06", "Ab1!" + "a".repeat(29)} // 33 ký tự
        };
    }

    @Test(
            dataProvider = "matKhauSai",
            groups = {"backend", "regression"},
            description = "Backend từ chối mật khẩu sai khi gửi thẳng HTTP")
    public void testMatKhauSai(String id, String password) throws Exception {
        String email = newEmail();
        expectMessage(
                post("/register", registration(email, "0912345678", password, password)),
                PASSWORD_ERROR);
        expectMessage(
                post("/login", Map.of("email", email, "password", password)),
                "Email này chưa có trong hệ thống.");
    }

    @DataProvider(name = "soDienThoaiSai")
    public Object[][] soDienThoaiSai() {
        return new Object[][] {
            {"W4_BE_T01", "091234567"},
            {"W4_BE_T02", "09123456789"},
            {"W4_BE_T03", "1912345678"}
        };
    }

    @Test(
            dataProvider = "soDienThoaiSai",
            groups = {"backend", "regression"},
            description = "Backend chặn điện thoại sai dù không có HTML validation")
    public void testSoDienThoaiSai(String id, String phone) throws Exception {
        String email = newEmail();
        expectMessage(
                post("/register", registration(email, phone, "Abcd123!", "Abcd123!")),
                "Số điện thoại phải gồm đúng 10 chữ số và bắt đầu bằng số 0.");
        expectMessage(
                post("/login", Map.of("email", email, "password", "Abcd123!")),
                "Email này chưa có trong hệ thống.");
    }

    @Test(
            groups = {"backend", "regression"},
            description = "W4_BE_02 - Không ghi tài khoản khi xác nhận mật khẩu khác")
    public void testXacNhanMatKhauSai() throws Exception {
        String email = newEmail();
        expectMessage(
                post("/register", registration(email, "0912345678", "Abcd123!", "Abcd123@")),
                "Mật khẩu nhập lại không khớp.");
        expectMessage(
                post("/login", Map.of("email", email, "password", "Abcd123!")),
                "Email này chưa có trong hệ thống.");
    }

    @Test(
            groups = {"backend", "regression"},
            description = "W4_BE_03 - Email trùng bị chặn, mật khẩu cũ vẫn đăng nhập được")
    public void testEmailTrung() throws Exception {
        String email = newEmail();
        createAccount(email);
        expectMessage(
                post("/register", registration(email, "0912345678", "Abcd123@", "Abcd123@")),
                "Email đã tồn tại.");
        expectRedirect(post("/login", Map.of("email", email, "password", "Abcd123!")), "/home");
    }

    @Test(
            groups = {"backend", "regression"},
            description = "W4_BE_04 - Sai mật khẩu không tạo phiên admin")
    public void testSaiMatKhau() throws Exception {
        String email = newEmail();
        createAccount(email);
        expectMessage(
                post("/login", Map.of("email", email, "password", "Abcd123@")),
                "Mật khẩu không đúng hoặc tài khoản đang bị khóa.");
        expectRedirect(get("/admin/categories"), "/login?session=expired");
    }

    @Test(
            groups = {"backend", "regression"},
            description = "W4_BE_05 - Email sai định dạng gửi thẳng server")
    public void testEmailSaiDinhDang() throws Exception {
        expectMessage(
                post(
                        "/register",
                        registration("khongcoemail", "0912345678", "Abcd123!", "Abcd123!")),
                "Email không đúng định dạng. Ví dụ: ten@gmail.com.");
    }

    @Test(
            groups = {"backend", "smoke"},
            description = "W4_BE_06 - Chưa đăng nhập bị chặn trang admin")
    public void testChuaDangNhap() throws Exception {
        expectRedirect(get("/admin/categories"), "/login?session=expired");
    }
}
