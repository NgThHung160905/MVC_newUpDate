<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đăng ký - Hệ thống Quản lý Khám Bệnh</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <style>
        body {
            background-color: #f4f7f6;
            display: flex;
            align-items: center;
            justify-content: center;
            height: 100vh;
            margin: 0;
        }
        .register-card {
            background: #fff;
            border-radius: 10px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            overflow: hidden;
            width: 100%;
            max-width: 450px;
        }
        .register-header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 30px 20px;
            text-align: center;
        }
        .register-body {
            padding: 30px;
        }
    </style>
</head>
<body>

<div class="register-card">
    <div class="register-header">
        <h4 class="mb-2"><i class="bi bi-hospital"></i> Quản Lý Khám Bệnh</h4>
        <p class="mb-0 text-white-50">Đăng ký tài khoản mới</p>
    </div>
    <div class="register-body">
        <c:if test="${not empty error}">
            <div class="alert alert-danger py-2 px-3 text-center" role="alert">
                ${error}
            </div>
        </c:if>

        <form action="${pageContext.request.contextPath}/register" method="POST">
            <div class="mb-3">
                <label class="form-label text-muted small mb-1">Tên đăng nhập</label>
                <input type="text" name="username" class="form-control" required>
            </div>
            <div class="mb-3">
                <label class="form-label text-muted small mb-1">Họ và tên</label>
                <input type="text" name="fullname" class="form-control" required>
            </div>
            <div class="mb-3">
                <label class="form-label text-muted small mb-1">Email</label>
                <input type="email" name="email" class="form-control">
            </div>
            
            <div class="mb-3">
                <label class="form-label text-muted small mb-1">Quyền hạn</label>
                <select name="roleName" class="form-select" required>
                    <option value="DOCTOR">Bác sĩ</option>
                    <option value="RECEPTIONIST">Nhân viên tiếp tân</option>
                    <!-- Admin usually created via db script, not open reg -->
                </select>
            </div>

            <div class="mb-3">
                <label class="form-label text-muted small mb-1">Mật khẩu</label>
                <input type="password" name="password" class="form-control" required>
            </div>
            <div class="mb-4">
                <label class="form-label text-muted small mb-1">Nhập lại Mật khẩu</label>
                <input type="password" name="confirmPassword" class="form-control" required>
            </div>
            
            <button type="submit" class="btn btn-primary w-100 py-2" style="background: #667eea; border: none;">Đăng ký</button>
            
            <div class="mt-3 text-center">
                <small class="text-muted">Đã có tài khoản? <a href="${pageContext.request.contextPath}/login" style="color: #667eea; text-decoration: none;">Đăng nhập ngay</a></small>
            </div>
        </form>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
