# Hướng dẫn chạy dự án Hệ thống Quản lý Khám Bệnh (ClinicCare)

Dự án đã được xây dựng hoàn chỉnh theo kiến trúc Java Web MVC.

## 1. Yêu cầu hệ thống
- Java JDK 11 hoặc mới hơn.
- Apache Tomcat 9.
- SQL Server (Phiên bản bất kỳ).
- IDE: IntelliJ IDEA, Eclipse, hoặc NetBeans.
- Maven (Được tích hợp sẵn trong IDE).

## 2. Thiết lập Cơ sở dữ liệu (Database)
1. Mở **SQL Server Management Studio (SSMS)**.
2. Mở file `database.sql` nằm ở thư mục gốc của dự án.
3. Chạy toàn bộ lệnh trong file này (Bấm `F5` hoặc nút `Execute`). 
   - Script này sẽ tự động tạo database `KhamBenh`, tạo 20 bảng, thiết lập Foreign Key và insert dữ liệu mẫu.

## 3. Cấu hình kết nối (JDBC)
1. Mở file `src/main/java/com/khambenh/utils/DBContext.java`.
2. Kiểm tra chuỗi kết nối:
   ```java
   String url = "jdbc:sqlserver://localhost:1433;databaseName=KhamBenh;encrypt=true;trustServerCertificate=true";
   String user = "sa"; // Sửa thành username SQL Server của bạn
   String password = "123456"; // Sửa thành mật khẩu SQL Server của bạn
   ```
3. Nếu bạn dùng cổng khác ngoài `1433`, hãy cập nhật lại ở biến `url`.

## 4. Chạy dự án (Run)

### Bằng IntelliJ IDEA:
1. Mở thư mục `KhamBenhMVC` trong IntelliJ.
2. Đợi Maven tải dependencies (Servlet, JSP, JSTL, mssql-jdbc).
3. Thêm cấu hình **Smart Tomcat** hoặc **Tomcat Server** cục bộ.
4. Chọn Artifact là `KhamBenhMVC:war exploded`.
5. Bấm **Run** (Shift + F10).

### Bằng NetBeans:
1. `File -> Open Project` và chọn thư mục `KhamBenhMVC`.
2. Chuột phải vào project -> `Clean and Build`.
3. Chuột phải vào project -> `Run`. NetBeans sẽ tự động deploy lên GlassFish hoặc Tomcat mà bạn đã cài sẵn.

## 5. Tài khoản đăng nhập mẫu
Hệ thống sử dụng mật khẩu mặc định là `123456`.
- **Admin**: `admin` / `123456`
- **Bác sĩ**: `doctor1` / `123456`
- **Lễ tân**: `nhanvien` / `123456`

*(Lưu ý: Bạn có thể đăng nhập bằng tài khoản `admin` để trải nghiệm tất cả các tính năng).*
