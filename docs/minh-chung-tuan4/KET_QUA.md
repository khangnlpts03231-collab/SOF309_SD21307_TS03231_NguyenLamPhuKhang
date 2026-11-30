# Kết quả kiểm chứng Tuần 4 — 30/11/2026

| Kiểm tra | Kết quả thực tế |
|---|---|
| AuthControllerTest | 63 lượt PASS, 0 failures/errors/skipped |
| AdminCategoryControllerTest | 16 lượt PASS, 0 failures/errors/skipped |
| ScreenshotListenerTest | 3 lượt PASS, 0 failures/errors/skipped; WebDriver mock |
| Biên dịch | 15 file test biên dịch thành công với compiler release 17, JDK 21 |
| Maven package | BUILD SUCCESS; tạo celine-closset-web.war |
| TestNG provider / suite chính | Dry-run nhận 32 lượt và cấu hình đúng provider; chưa thực thi thân test/config trình duyệt |
| Frontend thật | Chưa chạy: không có Tomcat/SQL Server của sinh viên trong môi trường này |
| Backend HTTP thật | Chưa chạy: localhost:8080 tại đây không có web đang phục vụ |
| Demo failure / ảnh Chrome thật | Chưa chạy trên Celine; cần chạy testng-demo-fail.xml sau khi web mở |

Lệnh kiểm tra thực: `mvn package -Dtest=AuthControllerTest,AdminCategoryControllerTest,ScreenshotListenerTest`.

Kiểm tra cấu hình: `mvn -Pui verify -Dtestng.mode.dryrun=true`. **Dù TestNG in “32, failures 0” ở dry-run, đây không phải kết quả PASS chức năng**, vì TestNG bỏ qua thực thi. Không đính kèm XML/HTML dry-run vào minh chứng web. Cần chạy lại `mvn -Pui verify` không có cờ dryrun trên máy sinh viên, giữ report thật rồi cập nhật bảng TEST_CASES.

Ba file TXT kèm theo là report JUnit thực, không chứa kết quả Selenium giả. Unit Controller mock DAO nên chưa chứng minh truy vấn SQL. TestNG HTTP gọi server và kiểm tra lưu tài khoản gián tiếp qua đăng nhập khi được thực thi trên web thật.
