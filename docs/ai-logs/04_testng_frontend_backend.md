# Nhật ký AI — Tuần 4 — 02/12/2026

Người thực hiện: Nhóm Khang – Huyền – Khải.

Yêu cầu: nâng cấp dự án Celine Closet với JUnit/TestNG/Selenium, nhiều bộ dữ liệu đúng/sai, CRUD phụ thuộc, ảnh lỗi, Test Plan/Test Cases có dữ liệu và expected cụ thể; tạo ZIP chạy được trong Eclipse và CMD riêng.

Đối chiếu source: Controller đăng nhập/đăng ký, filter/session, JSP form, Controller CRUD danh mục sản phẩm, DAO/service và cấu hình DB. Giữ các test JUnit hiện có, định dạng lại; không thay đổi expected chỉ để làm xanh. Ba ca listener kiểm tra hạ tầng, không thay cho Chrome thật.

Thực hiện: Maven tách Surefire/JUnit và Failsafe/TestNG; Selenium 4.54.0; DataProvider đăng nhập; groups; dependsOnMethods; listener; suites tách frontend/backend/demo. Với ba dự án riêng có SQL fixture qa_admin_w4/qa_locked_w4, không reset DB. Bộ Celine dùng dữ liệu mẫu của nhóm.

Kiểm chứng và giới hạn: xem minh-chung-tuan4/KET_QUA.md. JUnit đã thực thi; dry-run không tính là kết quả web. Cần chạy web với SQL Server của nhóm để có Actual/Status và minh chứng thật.
