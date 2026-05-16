<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<div class="col-md-2 sidebar d-none d-md-block d-flex flex-column">
    <h4 class="text-center mb-4"><i class="bi bi-heart-pulse text-danger"></i> Quản Lý Phòng Khám</h4>
    <hr class="text-white mx-3">
    <a href="${pageContext.request.contextPath}/home" class="${pageContext.request.requestURI.endsWith('/home.jsp') || pageContext.request.requestURI.endsWith('/home') ? 'active' : ''}"><i class="bi bi-speedometer2 me-2"></i> Dashboard</a>
    
    <c:if test="${sessionScope.LOGIN_USER.roleName == 'ADMIN' || sessionScope.LOGIN_USER.roleName == 'RECEPTIONIST' || sessionScope.LOGIN_USER.roleName == 'DOCTOR'}">
        <a href="${pageContext.request.contextPath}/patients"><i class="bi bi-people me-2"></i> Bệnh Nhân</a>
        <a href="${pageContext.request.contextPath}/doctors"><i class="bi bi-person-badge me-2"></i> Bác Sĩ</a>
        <a href="${pageContext.request.contextPath}/medicines"><i class="bi bi-capsule me-2"></i> Quản Lý Thuốc</a>
    </c:if>
    
    <c:if test="${sessionScope.LOGIN_USER.roleName == 'DOCTOR' || sessionScope.LOGIN_USER.roleName == 'ADMIN'}">
        <a href="${pageContext.request.contextPath}/diagnosis"><i class="bi bi-clipboard2-pulse me-2"></i> Lịch sử khám</a>
        <a href="${pageContext.request.contextPath}/prescriptions"><i class="bi bi-file-earmark-medical me-2"></i> Toa Thuốc</a>
    </c:if>

    <div class="mt-auto p-3 text-white-50" style="font-size: 0.85rem;">
        <hr class="text-white-50">
        <p class="mb-1"><i class="bi bi-geo-alt-fill text-danger"></i> <strong>Địa chỉ:</strong> "sửa lại trong sidebar.jsp"</p>
        <p class="mb-0"><i class="bi bi-telephone-fill text-success"></i> <strong>SĐT:</strong> "sửa lại trong sidebar.jsp"</p>
    </div>
</div>
