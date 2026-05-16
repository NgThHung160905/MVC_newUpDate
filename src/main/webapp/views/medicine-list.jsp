<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<jsp:include page="header.jsp" />
<jsp:include page="sidebar.jsp" />
<jsp:include page="topbar.jsp" />

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="h3 mb-0 text-gray-800">Danh mục Thuốc</h2>
    <c:if test="${sessionScope.LOGIN_USER.roleName == 'ADMIN'}">
        <a href="${pageContext.request.contextPath}/medicines?action=add" class="btn btn-primary"><i class="bi bi-plus-circle"></i> Thêm thuốc mới</a>
    </c:if>
</div>

<div class="card shadow mb-4 border-0">
    <div class="card-body p-0">
        <div class="table-responsive">
            <table class="table table-hover table-striped align-middle mb-0">
                <thead class="table-light">
                    <tr>
                        <th>Mã thuốc</th>
                        <th>Tên thuốc</th>
                        <th>Đơn vị tính</th>
                        <th>Đơn giá</th>
                        <th>Trạng thái</th>
                        <th>Ghi chú</th>
                        <c:if test="${sessionScope.LOGIN_USER.roleName == 'ADMIN'}">
                            <th class="text-center">Thao tác</th>
                        </c:if>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="m" items="${medicines}">
                        <tr>
                            <td>${m.id}</td>
                            <td class="fw-bold">${m.name}</td>
                            <td>${m.unit}</td>
                            <td><fmt:formatNumber value="${m.price}" type="currency" currencySymbol="VNĐ" maxFractionDigits="0"/></td>
                            <td>
                                <c:if test="${m.active}"><span class="badge bg-success">Đang sử dụng</span></c:if>
                                <c:if test="${!m.active}"><span class="badge bg-secondary">Ngừng sử dụng</span></c:if>
                            </td>
                            <td><span class="text-muted small">${not empty m.note ? m.note : 'Chưa có'}</span></td>
                            <c:if test="${sessionScope.LOGIN_USER.roleName == 'ADMIN'}">
                                <td class="text-center">
                                    <a href="${pageContext.request.contextPath}/medicines?action=edit&id=${m.id}" class="btn btn-sm btn-outline-primary" title="Sửa"><i class="bi bi-pencil"></i></a>
                                    <a href="${pageContext.request.contextPath}/medicines?action=delete&id=${m.id}" class="btn btn-sm btn-outline-danger" onclick="return confirm('Bạn có chắc chắn muốn ngừng sử dụng thuốc này?');" title="Ngừng sử dụng"><i class="bi bi-trash"></i></a>
                                </td>
                            </c:if>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty medicines}">
                        <tr><td colspan="7" class="text-center py-4">Không có dữ liệu thuốc.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />
