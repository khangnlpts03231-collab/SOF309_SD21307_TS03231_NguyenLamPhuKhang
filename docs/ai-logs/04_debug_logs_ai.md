# Nhật ký AI: Phân tích lỗi & Debug Logs (Tuần 5 - Y6)

* **Sinh viên:** Nguyễn Lâm Phú Khang (TS03231 – Lớp SD21307)
* **Dự án:** Celine Closet
* **Ngày thực hiện:** 06/12/2026

## 1. Ngữ cảnh & Mục tiêu
- Thu thập các stack trace lỗi thực tế trong quá trình chạy kiểm thử Selenium WebDriver, TestNG và cấu hình GitHub Actions trên Ubuntu (`ubuntu-latest`) cho dự án **Celine Closet**.
- Đưa stack trace cho AI phân tích nguyên nhân gốc rễ và xử lý triệt để mà **tuyệt đối không sửa đổi mã nguồn ứng dụng web (`src/main/`)**.

## 2. Câu lệnh đã gửi cho AI (Prompt)
> "Tôi đang chạy kiểm thử tự động dự án Celine Closet (Java Web + TestNG + Selenium WebDriver). Khi chạy trên GitHub Actions ubuntu-latest và máy local tôi gặp 2 lỗi:
> 1) `org.openqa.selenium.SessionNotCreatedException: Could not start a new session. Chrome failed to start: exited abnormally (DevToolsActivePort file doesn't exist)` trên Ubuntu runner.
> 2) `org.openqa.selenium.TimeoutException` / `java.net.ConnectException` khi CI runner chạy suite UI trỏ tới `http://localhost:8080/...` nhưng Ubuntu runner không có Tomcat/SQL Server đang chạy.
> Hãy phân tích stack trace và đề xuất cách xử lý chỉ nằm trong `src/test/` và `.github/workflows/test.yml`, không sửa code web trong `src/main/`."

## 3. Kết quả do AI sinh ra (Raw Output)
- **Lỗi 1 (`SessionNotCreatedException` trên Ubuntu CI):** Thiếu các cờ Chrome Headless bắt buộc cho môi trường container Linux (`--headless=new`, `--no-sandbox`, `--disable-dev-shm-usage`, `--window-size=1440,1000`).
- **Lỗi 2 (`ConnectException` / `TimeoutException` trên CI):** `LoginTest`, `CrudTest`, `BackendHttpTest` ở Tuần 4 được thiết kế chạy end-to-end với Tomcat + SQL Server cục bộ. Khi chạy trên GitHub Actions `ubuntu-latest` không có SQL Server/Tomcat, các ca này sẽ không kết nối được tới cổng `8080`.
- **Đề xuất:** Giữ nguyên các suite Tuần 4 (`testng.xml`, `testng-frontend.xml`, `testng-backend.xml`) để chạy kiểm thử thật trên máy local; đồng thời bổ sung `CiHeadlessSmokeTest` (khởi chạy `com.sun.net.httpserver.HttpServer` cục bộ trên cổng ngẫu nhiên `127.0.0.1:0` và chạy Chrome Headless thật) cùng `testng-ci.xml` cho pipeline CI.

## 4. Chỉnh sửa của Sinh viên & Lý do sửa
- **Kiểm tra lại mã nguồn `BaseUiTest.java`:** Xác nhận đã hỗ trợ `-Dheadless=true` và biến môi trường `CI=true` để tự thêm `--headless=new`, `--no-sandbox`, `--disable-dev-shm-usage`.
- **Không sửa `src/main/`:** Toàn bộ thay đổi chỉ bổ sung lớp `CiHeadlessSmokeTest.java` trong `src/test/java/com/poly/sof309/ui/tests/` và tệp `testng-ci.xml`.
- **Đồng bộ cơ sở dữ liệu local:** Xác nhận cơ chế lưu mật khẩu của dự án là **SHA-256 (64 ký tự hex) trong PasswordUtil.java** và đối chiếu kịch bản DB (CelineClossetDB (SHA-256) đã sẵn sàng trong database/CELINE_CLOSET_DATABASE.sql) để các ca kiểm thử local không gặp lỗi lệch tài khoản/mật khẩu.
