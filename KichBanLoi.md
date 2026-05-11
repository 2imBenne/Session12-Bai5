# Kịch bản lỗi (Scenario Analysis)

Dưới đây là 3 tình huống mà hệ thống có thể xử lý sai hoặc gây lỗi nếu cấu hình không đúng trong Spring Boot (dựa trên kiến thức Session 12):

## 1. Sai vị trí đặt file ảnh khiến giao diện không hiển thị
**Tình huống:** Người lập trình đặt ảnh đại diện (avatar) của bác sĩ sai thư mục, ví dụ đặt trong `src/main/resources/images` thay vì `src/main/resources/static/images`.
**Hậu quả:** 
Khi truy cập trang danh sách bác sĩ trên trình duyệt, các thẻ `<img src="/images/avatar.jpg">` sẽ không tải được ảnh. Spring Boot mặc định chỉ phục vụ các tài nguyên tĩnh (static resources) nếu chúng được đặt trong `static`, `public`, `resources` hoặc `META-INF/resources`. Nếu đặt sai, hệ thống sẽ trả về lỗi HTTP 404 (Not Found) cho các đường dẫn ảnh.

## 2. Sai cấu hình Port dẫn đến xung đột ứng dụng
**Tình huống:** Mặc định Spring Boot sử dụng port 8080. Nếu nhà phát triển không cấu hình `server.port=8081` trong `application.properties` và vô tình đang chạy một ứng dụng khác (hoặc dịch vụ khác như Tomcat, Jenkins) cũng ở port 8080.
**Hậu quả:** 
Hệ thống sẽ bị lỗi lúc khởi động (Application startup failed). Spring Boot sẽ ném ra lỗi `Web server failed to start. Port 8080 was already in use.` Ứng dụng quản lý bác sĩ sẽ không thể chạy.

## 3. Quên thêm dependency (ví dụ: spring-boot-starter-web) trong build.gradle
**Tình huống:** Nhà phát triển cấu hình Gradle nhưng quên khai báo hoặc khai báo sai thư viện `spring-boot-starter-web` thành `spring-boot-starter-webmvc` hoặc các phiên bản không phù hợp với lõi Spring Boot.
**Hậu quả:** 
Dự án sẽ không có các thư viện cần thiết như Tomcat nhúng, các Annotation như `@Controller`, `@GetMapping` sẽ báo lỗi không tìm thấy (Cannot resolve symbol) lúc compile. Nếu cố tình chạy, ứng dụng sẽ không khởi động được như một Web Application mà sẽ dừng ngay lập tức do không có Web Server nào được nhúng và lắng nghe yêu cầu.
