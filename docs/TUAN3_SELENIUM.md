> **Bản Tuần 3 lưu tham khảo.** UI đã chuyển sang TestNG ở Tuần 4; dùng [hướng dẫn hiện tại](TUAN4_SELENIUM_TESTNG.md), lệnh `mvn -Pui verify`. Các lệnh JUnit UI dưới đây thuộc phiên bản cũ.

# Chạy Tuần 3 — Celine Closet

## 1. Chuẩn bị

Dùng JDK 21, Chrome và Maven. Import project bằng Existing Maven Projects trong Eclipse. Khởi động Celine trên Tomcat 11 cùng SQL Server có CelineClossetDB. Xác nhận mở được trang /login.

Mặc định context là http://localhost:8080/celine-closset-web. Dùng context thực tế trong tab Servers của Eclipse nếu khác.

Tài khoản ADMIN theo script SQL mẫu là admin@celineclosset.vn / Admin@123. Nếu DB đã thay mật khẩu, đặt CELINE_ADMIN_EMAIL và CELINE_ADMIN_PASSWORD trong Environment của Maven Run Configuration. Test đăng ký tự tạo tài khoản khách bằng email qa_UUID@example.com, mật khẩu Khach123!.

Các ca ghi dữ liệu thật trong DB thử. Mỗi lần chạy đủ 8 ca tạo 4 khách QA và 1 danh mục thử. Luồng CRUD xóa mềm danh mục của nó sau khi kiểm tra. Tài khoản khách QA còn lại để đối chiếu, dọn theo quy trình quản trị khi cần. Không chạy lại script khởi tạo DB đang dùng vì script có thao tác xóa và tạo lại DB.

Bản ZIP có CHAY_SELENIUM.cmd để chạy nhanh sau khi web đã mở. CMD hỏi URL và tự tìm Maven hoặc tải Maven vào thư mục công cụ của Windows.

## 2. Chạy trên Eclipse

1. Run As → Maven build…
2. Goals nhập `-Pui test -DbaseUrl=http://localhost:8080/celine-closset-web`.
3. Chọn JRE JDK 21 rồi Run. Chrome tự mở cho từng test.
4. Xem 8 tests, Failures/Errors/Skipped và report trong target/surefire-reports.

Lệnh tại Terminal:

```sh
mvn -Pui test -DbaseUrl=http://localhost:8080/celine-closset-web
```

Maven tải ChromeDriver phù hợp qua Selenium Manager khi cần, lần đầu cần Internet.

Trên Eclipse cũng có thể chạy riêng LoginTest/RegisterTest/CrudTest qua Run As → JUnit Test. Runner trực tiếp không dùng profile Maven. Có thể đặt VM arguments `-DbaseUrl=...`.

## 3. Chạy lại JUnit

```sh
mvn test -Dtest=AuthControllerTest,AdminCategoryControllerTest
```

Profile ui chạy ba lớp UI. Khi không dùng profile, Maven loại tag ui. Hai lệnh có bộ kết quả riêng.

## 4. Đọc code trước thầy

- LoginPage định nghĩa locator email, password và nút submit.
- RegisterPage đọc đúng hoTen, soDienThoai, email, registerPassword, confirmPassword trong JSP.
- CategoryPage chứa form và bảng danh mục, chờ trang cũ stale sau submit, xử lý alert xác nhận xóa.
- Test lấy dữ liệu, gọi hành động Page Object rồi assert thông báo/URL/trạng thái.
- BaseUiTest mở Chrome mới, đóng sau ca. BasePage dùng WebDriverWait, implicit wait bằng 0.
- Chuỗi CRUD gói trong một phương thức để cùng thao tác bản ghi thử ngẫu nhiên.

## 5. Kết quả hiện tại và xử lý lỗi

Mã Selenium đã biên dịch và 79 JUnit đạt trên Linux. Chưa có lần chạy 8 ca UI trên Tomcat/SQL Server trong môi trường đóng gói. Cần chạy và giữ bằng chứng trên máy mình để hoàn thành nghiệm thu tuần 3.

Nếu báo connection refused/404, kiểm tra Tomcat và baseUrl. Nếu CRUD bị chuyển lại login, kiểm tra tài khoản ADMIN. Nếu TimeoutException, xem URL hiện tại, trạng thái web và locator trong Page Object. Nếu không tải được driver, kiểm tra Internet/proxy và phiên bản Chrome.

Ảnh Chrome, report và lỗi phát sinh phải lấy từ lần chạy thật. Có thể chạy `mvn -Pui test -Dheadless=true` khi cần không mở cửa sổ.
