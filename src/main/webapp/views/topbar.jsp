<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<div class="col-md-10">
    <div class="top-navbar">
        <h5 class="mb-0 text-muted"><i class="bi bi-list"></i> Hệ thống Quản lý Khám Bệnh</h5>
        <div class="dropdown">
            <button class="btn btn-light dropdown-toggle" type="button" data-bs-toggle="dropdown" aria-expanded="false">
                <i class="bi bi-person-circle text-primary"></i> Xin Chào, ${sessionScope.LOGIN_USER.fullname} <span class="badge bg-secondary ms-1">${sessionScope.LOGIN_USER.roleName}</span>
            </button>
            <ul class="dropdown-menu dropdown-menu-end">
                <li><a class="dropdown-item" href="#"><i class="bi bi-person"></i> Hồ sơ</a></li>
                <li><hr class="dropdown-divider"></li>
                <li><a class="dropdown-item text-danger" href="${pageContext.request.contextPath}/logout"><i class="bi bi-box-arrow-right"></i> Đăng xuất</a></li>
            </ul>
        </div>
    </div>
    <div class="main-content">
