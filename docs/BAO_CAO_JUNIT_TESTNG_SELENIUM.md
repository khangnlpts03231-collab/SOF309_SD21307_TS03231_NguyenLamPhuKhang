# Báo cáo / trình bày 3 công cụ — Celine Closet

| Nội dung thầy hỏi | JUnit | TestNG | Selenium |
|---|---|---|---|
| Test case | 79 nghiệp vụ + 3 hỗ trợ, mục 2/4 TEST_CASES | 32 invocation frontend/HTTP, mục 3 TEST_CASES | 17 lượt UI trong cùng bảng; được TestNG chạy |
| Class đã code | AuthControllerTest, AdminCategoryControllerTest; ScreenshotListenerTest | BackendHttpTest, LoginTest, RegisterTest, CrudTest; testng.xml | BaseUiTest; LoginPage, RegisterPage và trang CRUD; WebDriver |
| Kết quả | target/surefire-reports | target/failsafe-reports | Cùng report TestNG + Chrome thực tế; PNG trong screenshots khi fail |

**Cách nói đơn giản:** JUnit và TestNG là hai framework tổ chức/chạy test và assertion. Selenium điều khiển trình duyệt để nhập, bấm và đọc giao diện. Trong bài này JUnit dùng cho logic Java/Controller; TestNG dùng DataProvider, groups, dependsOnMethods, listener và suite; Selenium thực hiện thao tác Chrome. Selenium không thay thế JUnit/TestNG. Cả JUnit và TestNG đều có thể dùng để chạy kiểm thử trình duyệt hoặc backend; cách chia ở đây là tổ chức của dự án.

**Ví dụ đăng nhập:** TestNG lấy một dòng username/password từ DataProvider → Selenium mở Chrome, nhập và bấm → assertion của TestNG so sánh URL/thông báo với expected → TestNG ghi PASS/FAIL → listener lưu PNG nếu UI failure.

Trình bày từng cột theo thứ tự: mở bảng test case → mở class chỉ ra dữ liệu và assertion → chạy đúng suite → mở report. Không cộng số TestNG và Selenium vì các ca Selenium đã nằm trong số TestNG. Không dùng log của dự án/người khác làm kết quả của mình.

Tài liệu gốc: https://docs.junit.org/ · https://testng.org/ · https://www.selenium.dev/documentation/ .
