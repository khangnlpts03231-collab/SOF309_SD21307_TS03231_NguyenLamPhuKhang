# Nhật ký AI: Cấu hình CI/CD với GitHub Actions (Tuần 5 - Y5)

* **Sinh viên:** Nguyễn Lâm Phú Khang (TS03231 – Lớp SD21307)
* **Dự án:** Celine Closet
* **Repository:** `https://github.com/khangnlpts03231-collab/SOF309_SD21307_TS03231_NguyenLamPhuKhang`
* **Ngày thực hiện:** 06/12/2026

## 1. Ngữ cảnh & Mục tiêu
- Cấu hình workflow `.github/workflows/test.yml` chạy tự động mỗi khi `push` hoặc `pull_request` lên nhánh `main`/`master`.
- Chạy đồng thời bộ **Unit Test JUnit 5** (`82 JUnit 5 (AuthControllerTest: 63, AdminCategoryControllerTest: 16, ScreenshotListenerTest: 3)`) và kịch bản **Chrome Headless độc lập** (`CiHeadlessSmokeTest` qua `testng-ci.xml`) trên máy ảo `ubuntu-latest`.
- Tự động đóng gói báo cáo kiểm thử (`target/surefire-reports/`, `target/failsafe-reports/`) và ảnh chụp màn hình (`screenshots/`) lên tab **Artifacts** với tên `test-execution-results`.

## 2. Câu lệnh đã gửi cho AI (Prompt)
> "Hãy viết file `.github/workflows/test.yml` cho dự án Maven Celine Closet dùng JDK 17, chạy JUnit 5 và TestNG Selenium Chrome Headless trên ubuntu-latest mà không phụ thuộc SQL Server/Tomcat, sau đó upload toàn bộ báo cáo và thư mục screenshots lên Artifacts với tên `test-execution-results`."

## 3. Kết quả do AI sinh ra (Raw Output)
- Workflow sử dụng `actions/checkout@v4`, `actions/setup-java@v4` (`temurin`, JDK `17`, `cache: maven`), bước kiểm tra/cài đặt `google-chrome-stable` nếu runner chưa có sẵn, lệnh `mvn -B -Pui verify -Dtestng.suite=testng-ci.xml -Dheadless=true` và `actions/upload-artifact@v4` với `if: always()`.

## 4. Chỉnh sửa của Sinh viên & Lý do sửa
- **Sửa phiên bản JDK đúng với `pom.xml`:** Chốt đúng `java-version: '17'` khớp với cấu hình `maven-compiler-plugin` của dự án **Celine Closet** (tránh lỗi `invalid target release`).
- **Bổ sung `if-no-files-found: warn` và lưu ảnh minh chứng PASS:** Đảm bảo thư mục `screenshots/` luôn có ảnh chụp thực tế từ Chrome Headless (`ci_headless_pass_celine_closet.png`) trong gói `test-execution-results` ngay cả khi 100% test case đều Pass.
- **Sửa script đẩy Git (`DANG_GITHUB.ps1`):** Bổ sung thư mục `.github` vào danh sách đẩy lên GitHub (bản Tuần 4 trước đó chưa có `.github` nên workflow chưa được tự động cập nhật) và tuyệt đối không ghi đè `src/main/`.
