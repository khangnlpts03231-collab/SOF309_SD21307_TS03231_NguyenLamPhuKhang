# AI log — Tuần 3 Selenium POM

Ngày 26/11/2026, Nguyễn Lâm Phú Khang, TS03231, SD21307.

Yêu cầu của sinh viên là làm tuần tiếp theo của dự án Celine Closet sau 79 test JUnit.

Đã đọc lại README và hướng dẫn 6 tuần của repo giảng viên. Phần tuần 3 yêu cầu LoginPage, RegisterPage, CrudPage tương ứng dự án, explicit WebDriverWait và các kịch bản Chrome. Đối chiếu tên input, button, alert và bảng với JSP thực tế, chọn CategoryPage theo CRUD danh mục đang dùng.

Đầu ra gồm BasePage, LoginPage, RegisterPage, CategoryPage; BaseUiTest, LoginTest, RegisterTest, CrudTest. Có 8 ca UI và cấu hình Maven profile ui. Locator ở pages, test chỉ gọi hành động rồi assert. Không dùng Thread.sleep.

Code UI đã qua biên dịch cùng project và 79 JUnit chạy đạt. Chưa chạy end-to-end với SQL Server của sinh viên. Trạng thái ca UI giữ Chưa chạy. Không coi compilation hoặc JUnit mock là bằng chứng Chrome thao tác website thật.

Sinh viên cần xem TUAN3_SELENIUM.md, chạy web local rồi chạy profile ui, lưu ảnh thật và kết quả vào báo cáo. Các test đăng ký tạo khách QA có email ngẫu nhiên trong DB thử.
