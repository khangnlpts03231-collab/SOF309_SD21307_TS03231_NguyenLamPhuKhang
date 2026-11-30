# KẾ HOẠCH KIỂM THỬ CELINE CLOSET — TUẦN 4

Nguyễn Lâm Phú Khang · TS03231 · SD21307 · Cập nhật 30/11/2026.

## 1. Mục tiêu và phạm vi

Kiểm tra frontend bằng Selenium + TestNG, kiểm tra backend bằng JUnit Controller và HTTP gửi tới Tomcat thật. Đối chiếu với [lộ trình của thầy](https://github.com/tqbinh1268/SOF309-Kiem-Thu-Nang-Cao-Cung-AI/blob/main/docs/HUONG_DAN_CHI_TIET_6_TUAN.md): Tuần 4 yêu cầu DataProvider, groups, dependsOnMethods, listener chụp ảnh và testng.xml.

| Tầng | Công cụ và số lượt | Nội dung xác nhận | Giới hạn |
|---|---|---|---|
| Backend — unit | 79 JUnit Controller | Đăng ký, đăng nhập, session, phân quyền, CRUD danh mục; dữ liệu và lỗi ở biên | DAO được mock; chưa chứng minh SQL và JSP chạy thật |
| Frontend — UI | 17 TestNG + Selenium | Form đăng ký/đăng nhập, HTML constraint, 4 vai trò, thêm/đọc/sửa/ẩn/hiện/xóa danh mục | Cần Chrome, Tomcat, SQL Server và tài khoản mẫu |
| Backend — tích hợp HTTP | 15 TestNG + Java HttpClient | Gửi POST trực tiếp; server từ chối dữ liệu sai, không ghi tài khoản lỗi; lưu tài khoản đúng rồi đăng nhập, cookie/session, quyền admin, logout | Không dùng Mockito. Kiểm tra lưu dữ liệu gián tiếp qua đăng nhập; chưa có assertion SQL trực tiếp |
| Hạ tầng test | 3 JUnit listener | Lưu đúng byte ảnh do driver trả, không che lỗi gốc, không chụp ảnh HTTP | WebDriver được mock; chưa thay thế ảnh Chrome thật |

Tổng: **79 ca nghiệp vụ unit + 3 ca hỗ trợ đã chạy; 32 lượt tích hợp cần chạy với web thật**. Không cộng demo failure vào số ca nghiệm thu. Chưa bao phủ toàn bộ tính năng mua hàng, thanh toán, giao hàng và toàn bộ CSS/responsive.

## 2. Kế hoạch thực hiện cá nhân

| Nhân lực | Thời hạn | Ngày bắt đầu | Ngày bàn giao | Phương thức | Phạm vi và nhiệm vụ |
|---|---|---|---|---|---|
| Nguyễn Lâm Phú Khang | 1 buổi | 30/11/2026 | 30/11/2026 | Đọc source và đặc tả | Đối chiếu URL, field JSP, thông báo, tài khoản mẫu và quy tắc server |
| Nguyễn Lâm Phú Khang | 1 buổi | 30/11/2026 | 30/11/2026 | Selenium + TestNG | Chuyển UI sang TestNG, 4 bộ dữ liệu vai trò; smoke/regression và CRUD phụ thuộc |
| Nguyễn Lâm Phú Khang | 1 buổi | 30/11/2026 | 30/11/2026 | HTTP + TestNG | Thêm 15 lượt kiểm tra server, validation, lưu tài khoản và session |
| Nguyễn Lâm Phú Khang | 1 buổi | 30/11/2026 | 30/11/2026 | JUnit + Maven | Chạy 79 ca Controller và 3 ca listener; biên dịch, đóng gói WAR |
| Nguyễn Lâm Phú Khang | 1 buổi trên máy cá nhân | Sau khi mở web | Khi hoàn thành lần chạy thật | Chrome / SQL Server / Tomcat | Chạy 32 lượt, giữ report XML/HTML, ảnh lỗi nếu có; cập nhật Actual/Status trong TEST_CASES |
| Nguyễn Lâm Phú Khang | Sau retest | Khi phát hiện lỗi | Trước nộp bổ sung | GitHub | Ghi lỗi, sửa đúng nguyên nhân, chạy lại ca liên quan; nộp link commit |

Mốc Tuần 4 của thầy: 23–29/11/2026. Bản này được bổ sung ngày 30/11; không ghi lùi ngày thực hiện.

## 3. Môi trường và dữ liệu

- JDK 21 có java và javac, Maven 3.9.x; compiler release 17; Eclipse, Tomcat 11, SQL Server với CelineClossetDB.
- Chrome, Selenium 4.20.0, TestNG 7.10.2, JUnit 5.10.2, Mockito 5.14.2.
- URL mặc định: http://localhost:8080/celine-closset-web. Truyền `-DbaseUrl=...` nếu Eclipse đặt context khác.
- Kiểm tra kết nối trong src/main/resources/META-INF/persistence.xml. Dùng DB thử có dữ liệu mẫu; không chạy lại SQL khởi tạo trên DB đang dùng vì script xóa và tạo lại DB.

| Vai trò | Email mẫu | Mật khẩu mẫu | Trang sau đăng nhập |
|---|---|---|---|
| ADMIN | admin@celineclosset.vn | Admin@123 | /admin/dashboard |
| CUSTOMER | customer@demo.vn | Customer@123 | /home |
| STAFF | staff@celineclosset.vn | Staff@123 | /admin/orders |
| DELIVERY | staff2@celineclosset.vn | Delivery@123 | /admin/order-tracking |

Đây là tài khoản thử từ SQL của dự án. Nếu ADMIN đã đổi, cấu hình CELINE_ADMIN_EMAIL/CELINE_ADMIN_PASSWORD trong Run Configurations > Environment. Các vai trò khác sửa dữ liệu tại LoginTest#taiKhoan cho khớp DB thử. Không khóa tài khoản mẫu trong lúc test; ca tài khoản khóa hiện chỉ được mô phỏng trong JUnit, chưa có fixture khóa thật cho Selenium.

Email test dùng UUID, tránh trùng giữa các lần chạy. Chạy đủ suite tạo tối đa 7 khách QA mới (4 từ UI, 3 từ HTTP). Khách QA giữ lại để đối chiếu và dọn qua quản trị khi cần. CRUD chỉ thao tác danh mục QA_W4_UUID do chính lượt đó tạo; xóa mềm trong luồng và thử dọn ở AfterClass. Nếu web hỏng lúc dọn, bản ghi thử có thể còn lại.

## 4. Cách chạy và phân nhóm

| Lệnh Maven | Mục đích | Số lượt dự kiến |
|---|---|---|
| `mvn test` | JUnit; không cần mở web | 82 = 79 Controller + 3 listener |
| `mvn -Pui verify` | JUnit + toàn bộ frontend/backend thật | 82 JUnit + 32 TestNG |
| `mvn -Pui verify -Dtestng.suite=testng-frontend.xml` | JUnit + frontend | 82 + 17 |
| `mvn -Pui verify -Dtestng.suite=testng-backend.xml` | JUnit + HTTP backend; không mở Chrome | 82 + 15 |
| `mvn -Pui verify -Dtestng.suite=testng-smoke.xml` | Nhóm smoke | 82 + 8 |
| `mvn -Pui verify -Dtestng.suite=testng-demo-fail.xml` | Trình diễn test đỏ và ảnh lỗi | 82 + 1 demo cố ý fail |

Thêm `-DbaseUrl=http://localhost:8080/celine-closset-web` và tùy chọn `-Dheadless=true`. Không dùng `-DskipTests` khi nghiệm thu. Maven Surefire chạy JUnit, Failsafe chạy TestNG; cấu hình tách provider để tránh TestNG bị bỏ qua khi cùng có JUnit. SampleControllerTest trong mẫu thầy được giữ làm tham khảo và loại khỏi lần chạy nghiệp vụ.

Nhóm smoke: đăng nhập 4 vai trò, thêm/đọc danh mục, HTTP đăng ký→đăng nhập→đăng xuất, khách chưa đăng nhập bị chặn. Regression: lỗi form, HTTP dữ liệu sai, sửa/ẩn/hiện/xóa danh mục. Chuỗi CRUD: thêm → đọc → sửa → ẩn/hiện → xóa. Nếu ca trước fail, ca phụ thuộc SKIP; SKIP không phải PASS. Các lớp chạy tuần tự, mỗi lớp UI giữ 1 Chrome; LoginTest xóa cookie trước từng lần đăng nhập.

## 5. Tiêu chí nghiệm thu

| Mốc | Điều kiện |
|---|---|
| Entry | Mở /login được; SQL Server thử kết nối tốt; 4 tài khoản mẫu hợp lệ; JDK 21, Maven và Chrome sẵn sàng |
| Tạm dừng | Web/DB không chạy, sai context, ChromeDriver không khởi động hoặc sai fixture; giữ log, sửa môi trường rồi chạy lại |
| Exit unit | 82 lượt, failures=errors=skipped=0 |
| Exit tích hợp | 32 lượt thực sự chạy trên Celine; failures=errors=skipped=0; kiểm tra đủ dữ liệu và phụ thuộc |
| Listener | Khi UI fail, ảnh PNG thật nằm trong screenshots/; backend không có Chrome nên giữ stack trace HTTP trong report |
| Minh chứng | target/surefire-reports, target/failsafe-reports/index.html hoặc emailable-report.html, XML và screenshots khi có lỗi |
| Demo đỏ | Expected cố ý sai trong suite demo; report và ảnh được ghi nhãn demo, không báo thành bug website |

Dữ liệu sai bị từ chối đúng yêu cầu là **test PASS**. Assertion khác mong đợi là failure; lỗi driver/config/server cần đọc trace để phân biệt lỗi môi trường và lỗi sản phẩm. Không sửa expected chỉ để làm xanh.

## 6. Trạng thái và quản lý lỗi

Kết quả kiểm chứng nằm trong [minh-chung-tuan4/KET_QUA.md](minh-chung-tuan4/KET_QUA.md). 32 lượt web thật đang chờ môi trường của sinh viên; không dùng kết quả dry-run làm kết quả nghiệm thu.

| ID lỗi | Test ID / phương thức | Dữ liệu | Mong đợi | Thực tế | Mức độ | Retest | Bằng chứng |
|---|---|---|---|---|---|---|---|
| Ghi khi phát hiện | Theo bảng TEST_CASES | Giữ đúng dữ liệu đã chạy | Theo đặc tả | Response/URL/trace | Theo ảnh hưởng | Chưa chạy / đạt / chưa đạt | Report + ảnh nếu UI |
