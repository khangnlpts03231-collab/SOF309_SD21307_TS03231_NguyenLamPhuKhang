# Kết quả kiểm chứng — 02/12/2026

Nguồn ban đầu: commit `ab0a25d3f252c5e931de4f87fde3c35b4dc7e888` của repository tương ứng; bản ZIP có các cập nhật Tuần 4 mô tả trong Test Plan.

## JUnit thực thi trên Linux / JDK 21

| Class | Tests | Failures | Errors | Skipped |
|---|---|---|---|---|
| vn.celineclosset.controller.AdminCategoryControllerTest | 16 | 0 | 0 | 0 |
| vn.celineclosset.controller.AuthControllerTest | 63 | 0 | 0 | 0 |
| vn.celineclosset.support.ScreenshotListenerTest | 3 | 0 | 0 | 0 |
| **Tổng** | **82** | **0** | **0** | **0** |

Các TXT đi kèm là report thực. Test Controller mock DAO; ba test listener mock WebDriver. Byte PNG dùng trong unit listener không phải ảnh Chrome thật.

`mvn package`: **BUILD SUCCESS**; mã ứng dụng và test biên dịch, WAR đóng gói thành công. Selenium 4.54.0 / TestNG 7.10.2 / JUnit 5.10.2 / Mockito 5.14.2. Windows launcher được chuẩn bị trong ZIP; chưa thực thi trên Windows tại môi trường này.

## Kiểm tra cấu hình TestNG — không phải kết quả chức năng

- Suite chính được phát hiện đủ 32 lượt: 17 frontend và 15 HTTP backend.
- Đã kiểm tra các suite frontend/backend/smoke/demo riêng và thứ tự phụ thuộc bằng dry-run. Demo ở dry-run không thực thi assertion nên không đỏ; khi chạy thật, demo phải có 1 failure assertion.
- Dry-run bỏ qua thân test và setup. Dù output ghi 0 failures, **không được dùng làm PASS của web**. Không đính kèm XML/HTML dry-run vào minh chứng nghiệm thu.
- Chưa có Tomcat + SQL Server của người dùng ở môi trường này; UI/HTTP thật cần chạy trên máy từng bạn với DB thử đúng dữ liệu.
- Chạy thật bằng `mvn -Pui verify` (không có testng.mode.dryrun), mở target/failsafe-reports và ảnh screenshots nếu có lỗi, rồi cập nhật TEST_CASES.

## Log Khang đã gửi trong hội thoại

Log Windows kết thúc 02/12/2026 18:11:37 +07:00 ghi **82 JUnit, 17 TestNG frontend, 0 failures/errors/skipped, BUILD SUCCESS**. Đây là bằng chứng do Khang cung cấp cho bản trước (Selenium 4.20.0), chưa phải retest bản ZIP Selenium 4.54.0 hiện tại. 15 lượt HTTP backend không xuất hiện trong log đó. Huyền/Khải cần chạy trên môi trường của mình để có report riêng.
