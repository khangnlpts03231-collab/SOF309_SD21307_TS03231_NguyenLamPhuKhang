# Chạy Tuần 4 — frontend và backend Celine Closet

## 1. Mở dự án

1. Giải nén ZIP. Trong Eclipse chọn File → Import → Maven → Existing Maven Projects, chọn thư mục có pom.xml.
2. Chọn JDK 21 trong Window → Preferences → Java → Installed JREs. Chuột phải project → Maven → Update Project → OK.
3. Cấu hình SQL Server như dự án đang chạy. Giữ DB hiện có; script khởi tạo có lệnh xóa DB.
4. Trong Servers, chỉ giữ **một bản Celine** ở Tomcat để tránh Multiple Contexts. Run on Server, mở http://localhost:8080/celine-closset-web/login.
5. Có Chrome và Internet cho lần tải thư viện/ChromeDriver đầu tiên. Không cần tự tải ChromeDriver khi Selenium Manager hoạt động.

## 2. Chạy bằng Eclipse, không cần cài thêm plugin TestNG

Chuột phải project → Run As → Maven build…

- Goals: `-Pui verify -DbaseUrl=http://localhost:8080/celine-closset-web`
- Tab JRE: chọn JDK 21.
- Run. Xem Console và giữ Tomcat đang chạy. Chrome sẽ tự nhập/bấm; không thao tác vào Chrome khi test đang chạy.

Console phải có JUnit **82 lượt** và TestNG **32 lượt** khi chạy đủ và không có lỗi setup. Maven runner không hiện thanh xanh trong tab JUnit; đọc Console và báo cáo.

Nếu đã cài plugin TestNG cho Eclipse: chuột phải `testng.xml` → Run As → TestNG Suite. Cách này chỉ chạy 32 lượt TestNG; JUnit chạy riêng. Đổi URL bằng VM arguments `-DbaseUrl=...` khi dùng runner TestNG.

## 3. Chạy từng phần

```sh
mvn test
mvn -Pui verify -Dtestng.suite=testng-frontend.xml
mvn -Pui verify -Dtestng.suite=testng-backend.xml
mvn -Pui verify -Dtestng.suite=testng-smoke.xml
```

Mỗi lệnh profile ui ở trên chạy unit trước rồi chạy suite được chọn. BackendHttpTest dùng HTTP thật, không cần Chrome, nhưng vẫn cần Tomcat và SQL Server. Các kiểm tra Controller dùng Mockito nằm ở src/test/java/vn/celineclosset/controller, chạy độc lập với DB.

Trong ZIP còn có `CHAY_TUAN4.cmd` và `CHAY_TUAN4.ps1`: chạy CMD để chọn phần cần test. CMD không đăng GitHub và không chạy SQL khởi tạo. Nếu Maven chưa có, script tải Maven chính thức vào LOCALAPPDATA; cần Internet. Chọn JDK 21 đã cài nếu script hỏi đường dẫn. Có thể dùng Maven build trong Eclipse khi không muốn dùng CMD.

## 4. Mở file nào để giải thích cho thầy

| File | Giải thích |
|---|---|
| LoginTest.java | DataProvider 4 tài khoản, gọi LoginPage, assert URL đúng vai trò; ca sai mật khẩu/email riêng |
| RegisterTest.java | Đăng ký đúng, thiếu chữ hoa, xác nhận sai, email trùng; checkValidity ở frontend |
| CrudTest.java | dependsOnMethods bảo đảm thêm thành công rồi mới sửa/xóa; AfterClass dọn danh mục thử |
| BackendHttpTest.java | POST trực tiếp vượt qua HTML; assert HTTP/message và không tạo tài khoản lỗi; giữ cookie khi đăng nhập |
| ScreenshotListener.java | onTestFailure chụp Chrome vào screenshots; giữ lỗi gốc nếu việc chụp ảnh cũng lỗi |
| testng.xml | Ghép listener và 4 lớp, chạy tuần tự |

Bảng dữ liệu/expected/phương thức đầy đủ ở TEST_CASES.md. Tài khoản mẫu ở TEST_PLAN.md. Có 32 lượt vì DataProvider nhân một phương thức thành nhiều bộ dữ liệu.

## 5. Trình diễn test đỏ có chủ đích

Khi web đã mở:

```sh
mvn -Pui verify -Dtestng.suite=testng-demo-fail.xml
```

DemoFailureTest mở /login nhưng cố ý mong URL /duong-dan-co-y-sai. Mong đợi: **1 failure**, BUILD FAILURE và một PNG trong screenshots/. Đây là ví dụ assertion sai, không chứng minh web có bug. Suite nghiệm thu testng.xml không chứa demo. Nếu Chrome/Tomcat chưa chạy được thì sửa môi trường trước, vì lỗi setup không phải failure assertion cần trình diễn.

## 6. Sau khi chạy

1. Mở target/failsafe-reports/index.html hoặc emailable-report.html và XML tương ứng; unit ở target/surefire-reports.
2. Nếu fail, xem stack trace, ảnh screenshots/ (UI), dữ liệu và expected. Nếu SKIP do dependency, sửa ca gốc trước.
3. Ghi Actual/Status và link report vào TEST_CASES.md, ghi lỗi nếu có, retest.
4. Chỉ nộp kết quả PASS khi đã chạy thật. Dry-run chỉ kiểm tra phát hiện test/cấu hình, không nghiệm thu chức năng.
