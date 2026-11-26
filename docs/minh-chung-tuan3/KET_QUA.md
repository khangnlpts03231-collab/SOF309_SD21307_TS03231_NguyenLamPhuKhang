# Kiểm tra mã Tuần 3

26/11/2026, Linux, Temurin JDK 21, Maven 3.9.9.

- Toàn bộ mã main và test, gồm các lớp Selenium mới, biên dịch thành công.
- Lệnh mvn clean test -Dtest=AuthControllerTest,AdminCategoryControllerTest chạy 79 lượt, Failures=0, Errors=0, Skipped=0, BUILD SUCCESS.
- Các Page Object đã đối chiếu với JSP hiện tại.
- 8 ca UI chưa chạy end-to-end với web và SQL Server của sinh viên. Cần bằng chứng máy local để nghiệm thu.

Đóng gói WAR thành công bằng mvn package -DskipTests. WAR kiểm tra khả năng build, 8 ca UI vẫn chờ kiểm tra web/SQL thật.
