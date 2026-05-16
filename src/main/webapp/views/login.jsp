<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Đăng nhập - Hệ thống Quản lý Khám Bệnh</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
    <style>
        body {
            background-color: #f4f7f6;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .login-card {
            border: none;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.1);
            overflow: hidden;
        }
        .login-header {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            padding: 30px;
            text-align: center;
        }
        .login-body {
            padding: 40px;
            background: white;
        }
        .btn-login {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border: none;
        }
        .btn-login:hover {
            background: linear-gradient(135deg, #764ba2 0%, #667eea 100%);
        }
    </style>
</head>
<body>

<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-5">
            <div class="card login-card">
                <div class="login-header">
                    <h3><i class="bi bi-hospital"></i> Quản Lý Khám Bệnh</h3>
                    <p class="mb-0">Đăng nhập vào hệ thống</p>
                </div>
                <div class="login-body">
                    <c:if test="${not empty ERROR}">
                        <div class="alert alert-danger" role="alert">
                            ${ERROR}
                        </div>
                    </c:if>
                    <c:if test="${not empty param.error}">
                        <div class="alert alert-warning" role="alert">
                            ${param.error}
                        </div>
                    </c:if>
                    <c:if test="${param.registerSuccess == 'true'}">
                        <div class="alert alert-success" role="alert">
                            Đăng ký tài khoản thành công! Vui lòng đăng nhập.
                        </div>
                    </c:if>
                    <form action="${pageContext.request.contextPath}/login" method="POST">
                        <div class="mb-3">
                            <label for="username" class="form-label">Tên đăng nhập</label>
                            <input type="text" class="form-control" id="username" name="username" required autofocus>
                        </div>
                        <div class="mb-4">
                            <label for="password" class="form-label">Mật khẩu</label>
                            <input type="password" class="form-control" id="password" name="password" required>
                        </div>
                        <div class="d-grid">
                            <button type="submit" class="btn btn-primary btn-login btn-lg mb-3">Đăng nhập</button>
                        </div>
                    </form>
                    <div class="text-center">
                        <small class="text-muted">Chưa có tài khoản? <a href="${pageContext.request.contextPath}/register" style="color: #667eea; text-decoration: none; font-weight: 500;">Đăng ký ngay</a></small>
                    </div>
                    <div class="text-center mt-3 text-muted">
                        <small>Địa chỉ: "hãy chỉnh sửa ở mục login.jsp"</small>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
