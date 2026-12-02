# AI log — Tuần 3 Selenium POM

Ngày 26/11/2026, Nguyễn Lâm Phú Khang, TS03231, SD21307.

Yêu cầu của sinh viên là làm tuần tiếp theo của dự án Celine Closet sau 79 test JUnit.

Đã đọc lại README và hướng dẫn 6 tuần của repo giảng viên. Phần tuần 3 yêu cầu LoginPage, RegisterPage, CrudPage tương ứng dự án, explicit WebDriverWait và các kịch bản Chrome. Đối chiếu tên input, button, alert và bảng với JSP thực tế, chọn CategoryPage theo CRUD danh mục đang dùng.

Đầu ra gồm BasePage, LoginPage, RegisterPage, CategoryPage; BaseUiTest, LoginTest, RegisterTest, CrudTest. Có 8 ca UI và cấu hình Maven profile ui. Locator ở pages, test chỉ gọi hành động rồi assert. Không dùng Thread.sleep.

Code UI đã qua biên dịch cùng project và 79 JUnit chạy đạt. Chưa chạy end-to-end với SQL Server của sinh viên. Trạng thái ca UI giữ Chưa chạy. Không coi compilation hoặc JUnit mock là bằng chứng Chrome thao tác website thật.

Sinh viên cần xem TUAN3_SELENIUM.md, chạy web local rồi chạy profile ui, lưu ảnh thật và kết quả vào báo cáo. Các test đăng ký tạo khách QA có email ngẫu nhiên trong DB thử.


## Bổ sung Tuần 4 — 30/11/2026

Yêu cầu của sinh viên: “Thầy kêu kiểm thử frontend backend luôn và làm tuần 4 kiểm thử Selenium”.

Prompt triển khai: Đọc lộ trình Assignment và mã Celine hiện có. Giữ JUnit Controller, chuyển UI sang TestNG đơn giản, thêm DataProvider vai trò, smoke/regression, chuỗi CRUD phụ thuộc, listener lưu ảnh lỗi. Thêm HTTP backend thật để kiểm tra validation không qua HTML; cập nhật Test Plan/Test Cases với dữ liệu và expected rõ ràng. Không đánh dấu PASS cho ca chưa chạy trên web thật.

Đối chiếu: AuthController, BaseController, ValidationUtil, JSP đăng ký/đăng nhập, CategoryPage và SQL mẫu. Maven dùng JUnit provider cho unit, TestNG provider cho Failsafe để hai framework cùng chạy. 79 ca Controller được giữ; bổ sung 3 test cho listener. Suite chính có 17 UI + 15 HTTP. Demo failure tách suite. Tài khoản khóa thực chỉ có unit mock; chưa tạo fixture khóa cho UI.

Kiểm chứng: xem docs/minh-chung-tuan4/KET_QUA.md. Chạy trên Tomcat/SQL Server cá nhân và lưu bằng chứng thật là bước còn lại trước nghiệm thu. Dry-run không được dùng làm kết quả nghiệp vụ.


## Tuần 4 — cập nhật 02/12/2026

Đã bổ sung TestNG groups, DataProvider, CRUD phụ thuộc, listener và HTTP backend theo source dự án. Chi tiết yêu cầu, các phát hiện và kiểm chứng tại [04_testng_frontend_backend.md](04_testng_frontend_backend.md), [kết quả](../minh-chung-tuan4/KET_QUA.md).
