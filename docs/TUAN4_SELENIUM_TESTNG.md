# Chạy và trình bày Celine Closet — Tuần 4

## 1. Mở web

1. Giải nén ZIP; Eclipse → File → Import → Maven → Existing Maven Projects → chọn thư mục có pom.xml.
2. Chọn JDK 21 trong Installed JREs, chuột phải project → Maven → Update Project.
3. Dùng DB `CelineClossetDB` của dự án. Kiểm tra cấu hình kết nối trong source; không chạy lại script xóa/khởi tạo DB đang dùng.
4. Dùng tài khoản mẫu trong TEST_PLAN.md; có thể chỉnh biến môi trường admin theo DB nhóm.
5. Thêm **một bản** project vào Tomcat để tránh Multiple Contexts. Mở được http://localhost:8080/celine-closset-web/login.
6. Có Chrome; lần đầu cần Internet tải thư viện/driver.

## 2. Chạy nhanh bằng CMD

Nhấp CHAY_TUAN4.cmd, chọn 1 chạy tất cả; 2 chỉ frontend; 3 chỉ HTTP backend; 4 chỉ JUnit; 5 demo đỏ; 6 smoke. Các lựa chọn 1/2/3/5/6 đều chạy JUnit trước. Nhập URL thực tế nếu context trong Eclipse khác. CMD không đăng GitHub. Maven chưa có thì script tải Maven chính thức và kiểm SHA512. Launcher Windows được soạn cho PowerShell 5.1; môi trường kiểm chứng bản này là Linux nên cần chạy launcher tại máy Windows của bạn.

## 3. Chạy bằng Eclipse

Chuột phải project → Run As → Maven build… → tab JRE chọn JDK 21.

| Muốn chạy | Goals |
|---|---|
| JUnit | `test` |
| JUnit + frontend Selenium | `-Pui verify -Dtestng.suite=testng-frontend.xml` |
| JUnit + HTTP backend | `-Pui verify -Dtestng.suite=testng-backend.xml` |
| Toàn bộ | `-Pui verify` |

Thêm `-DbaseUrl=http://localhost:8080/celine-closset-web`. Dùng `-DstepDelayMs=300` để dễ quan sát; Chrome mở lớn và tắt hộp thoại password manager trong profile thử. Không cần cài plugin TestNG nếu chạy Maven. Nếu có plugin, chuột phải testng.xml → Run As → TestNG Suite, chỉ chạy TestNG.

## 4. Đọc kết quả ở đâu

- Console: phần Surefire có **82 JUnit**; phần Failsafe dùng TestNG có **32 lượt** khi chạy đầy đủ.
- JUnit: target/surefire-reports/*.txt hoặc TEST-*.xml.
- TestNG: target/failsafe-reports/index.html hoặc emailable-report.html; testng-results.xml.
- Ảnh UI lỗi: screenshots/*.png. PASS hết thì không có ảnh lỗi mới là bình thường.
- Chạy Maven không nhất thiết hiện thanh xanh trong tab JUnit của Eclipse.

Dữ liệu sai được chặn đúng → PASS. Kết quả thực tế khác expected → failure. Lỗi setup/driver/DB cần đọc trace. SKIP do dependency không phải PASS. Dòng camera giả lập trong SUP_02 là kiểm tra listener, không phải Chrome bị lỗi thật.

## 5. Trình diễn test đỏ

Goals `-Pui verify -Dtestng.suite=testng-demo-fail.xml`. Demo mở /login nhưng expected cố ý là /duong-dan-co-y-sai. Mong đợi 1 failure, BUILD FAILURE và ảnh Chrome thật. Nếu lỗi setup, sửa môi trường trước. Đây là demo assertion, không phải bằng chứng web có bug.

## 6. Đăng GitHub khi cần

DANG_GITHUB.cmd là script riêng: chọn đúng thành viên, đăng nhập GitHub qua Git for Windows nếu được hỏi. Script clone repo mới, chép source/tài liệu/SQL và commit/push thường. Không force push; không đăng CMD/PS1, target, screenshots, test-output. CHAY_TUAN4.cmd chỉ chạy test.

Xem docs/THANH_VIEN_VA_REPO.md để chọn đúng repo. Sau chạy thật, điền Actual/Status và nộp link commit cùng báo cáo/ảnh theo yêu cầu thầy.
