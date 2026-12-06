# Gợi ý thiết kế Slide bảo vệ SOF309 trên Canva (Tuần 6–7)

* **Sinh viên trình bày:** Nguyễn Lâm Phú Khang – MSSV: `TS03231` – Lớp: `SD21307`
* **Đề tài Web:** Celine Closet
* **Giảng viên hướng dẫn:** ThS. Trần Quang Bình
* **Thời lượng:** Thuyết trình 3–5 phút + Demo trực tiếp 3 phút

---

## Bố cục 8 Slide gọn đẹp (dễ làm nhanh trên Canva)

1. **Slide 1 – Trang bìa:**
   - Tiêu đề: *ASSIGNMENT SOF309 – KIỂM THỬ NÂNG CAO CÙNG AI*
   - Đề tài: **Celine Closet**
   - Thông tin: Nguyễn Lâm Phú Khang | TS03231 | Lớp SD21307 | GVHD: ThS. Trần Quang Bình.
2. **Slide 2 – Tổng quan dự án & Kiến trúc kiểm thử:**
   - Ứng dụng Web: Java Servlet/JSP + SQL Server (**cam kết giữ nguyên 100% mã nguồn web `src/main/`**).
   - Kiến trúc kiểm thử 4 lớp: JUnit 5 (Unit Test Controller) + TestNG Backend HTTP + Selenium POM Frontend + GitHub Actions CI/CD.
3. **Slide 3 – Đặc tả, Kế hoạch & Ma trận Test Case (Y1 & Y2):**
   - Các luồng kiểm thử trọng tâm: Đăng nhập, Đăng ký, CRUD **Danh mục sản phẩm**, phân quyền truy cập.
   - Kỹ thuật thiết kế: Phân vùng tương đương & Phân tích giá trị biên (độ dài mật khẩu, tài khoản bị khóa, trùng dữ liệu).
4. **Slide 4 – Kiểm thử đơn vị Controller với JUnit 5 (Y3):**
   - Áp dụng `@ParameterizedTest` + `@CsvSource`, `assertThrows`, `@Timeout` và Mockito cô lập DAO.
   - Kết quả: **82 JUnit 5 (AuthControllerTest: 63, AdminCategoryControllerTest: 16, ScreenshotListenerTest: 3)** – Pass 100% (chèn ảnh chụp log `mvn test`).
5. **Slide 5 – Kiểm thử giao diện Selenium POM & TestNG nâng cao (Y4):**
   - Tách rõ `pages/` (Locator + `WebDriverWait`, không dùng `Thread.sleep`) và `tests/`.
   - TestNG: `@DataProvider`, `@Parameters` + `@Optional`, `priority`, Test Groups (`smoke`, `regression`, `ci-headless`), `dependsOnMethods`, `ScreenshotListener` tự chụp ảnh khi fail vào `screenshots/`.
6. **Slide 6 – Tự động hóa CI/CD trên GitHub Actions (Y5):**
   - Pipeline `.github/workflows/test.yml` chạy trên `ubuntu-latest` với JDK 17 và Chrome Headless (`--headless=new --no-sandbox --disable-dev-shm-usage`).
   - Chèn 2 ảnh chụp: (1) Tab **Actions** sáng tích Xanh trên repo `https://github.com/khangnlpts03231-collab/SOF309_SD21307_TS03231_NguyenLamPhuKhang` và (2) Gói **`test-execution-results`** tải từ mục **Artifacts**.
7. **Slide 7 – Minh chứng làm việc cùng AI (Y6):**
   - Đủ 6 tệp trong `docs/ai-logs/` (`01` đến `06`).
   - Nêu rõ 2–3 điểm AI làm sai/thiếu mà sinh viên tự chỉnh sửa (ví dụ: không sửa `src/main/`, đồng bộ chuẩn thuật toán mật khẩu `SHA-256 (64 ký tự hex) trong PasswordUtil.java`, chỉnh JDK `17` và thêm `.github` vào quy trình đẩy Git).
8. **Slide 8 – Demo trực tiếp & Cảm ơn:**
   - Kịch bản Demo 3 phút: Mở tab GitHub Actions xanh -> Chạy `CHAY_TUAN5_CI_LOCAL.cmd` hoặc `mvn -Pui verify` trên máy -> Trả lời vấn đáp.
