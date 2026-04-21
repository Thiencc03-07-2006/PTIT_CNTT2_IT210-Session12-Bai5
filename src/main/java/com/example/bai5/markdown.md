# 1. Scenario Analysis – Các kịch bản lỗi thực tế

### Scenario 1 – Ảnh Avatar không hiển thị
**Nguyên nhân:**
Đặt sai thư mục:
`src/main/resources/images`

Thay vì:
`src/main/resources/static/images`

**Hệ quả:**
URL: `http://localhost:8081/med-manager/images/doctor1.png`
→ trả về **404 Not Found**

**Bản chất lỗi:**
Spring Boot chỉ serve static resources từ:
* `/static`
* `/public`
* `/resources`

### Scenario 2 – Lỗi xung đột Port (Port Conflict)
**Nguyên nhân:**
* Không đổi port → vẫn dùng 8080
* Một ứng dụng khác đã chạy

**Hệ quả:**
`Web server failed to start. Port 8080 was already in use.`

**Cách fix:**
`server.port=8081`

### Scenario 3 – Sai Context Path → API không truy cập được
**Nguyên nhân:**
`server.servlet.context-path=/med-manager`

Nhưng gọi API:
`http://localhost:8081/doctors`

**Đúng phải là:**
`http://localhost:8081/med-manager/doctors`

### Scenario 4 – Lombok không hoạt động
**Nguyên nhân:**
Thiếu:
`annotationProcessor 'org.projectlombok:lombok'`

**Hệ quả:**
* Getter/Setter không được generate
* Lỗi compile

### Scenario 5 – Validation không chạy
**Nguyên nhân:**
Khai báo sai scope:
`testImplementation 'spring-boot-starter-validation'`

**Hệ quả:**
`@NotNull`, `@Size` không có hiệu lực

### Scenario 6 – Form upload ảnh không hoạt động
**Nguyên nhân:**
Thiếu:
`enctype="multipart/form-data"`

**Hệ quả:**
File ảnh không được gửi lên server

## Kết luận phần 1
Các lỗi đều xuất phát từ:
* Sai config (properties)
* Sai dependency (Gradle)
* Sai convention của Spring Boot