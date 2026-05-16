<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="header.jsp" />
<jsp:include page="sidebar.jsp" />
<jsp:include page="topbar.jsp" />

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="h3 mb-0 text-gray-800">Danh sách Bác sĩ</h2>
    <c:if test="${sessionScope.LOGIN_USER.roleName == 'ADMIN'}">
        <a href="${pageContext.request.contextPath}/doctors?action=add" class="btn btn-primary"><i class="bi bi-plus-circle"></i> Thêm mới</a>
    </c:if>
</div>

<div class="card shadow mb-4 border-0">
    <div class="card-body p-0">
        <div class="table-responsive">
            <table class="table table-hover table-striped align-middle mb-0">
                <thead class="table-light">
                    <tr>
                        <th>Mã BS</th>
                        <th>Họ tên</th>
                        <th>Chuyên khoa</th>
                        <th>Điện thoại</th>
                        <th>Email</th>
                        <th>Trạng thái</th>
                        <c:if test="${sessionScope.LOGIN_USER.roleName == 'ADMIN'}">
                            <th class="text-center">Thao tác</th>
                        </c:if>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="d" items="${doctors}">
                        <tr>
                            <td>${d.id}</td>
                            <td class="fw-bold">${d.name}</td>
                            <td>${d.specialty}</td>
                            <td>${d.phone}</td>
                            <td>${d.email}</td>
                            <td>
                                <c:if test="${d.active}"><span class="badge bg-success">Đang làm việc</span></c:if>
                                <c:if test="${!d.active}"><span class="badge bg-secondary">Nghỉ việc</span></c:if>
                            </td>
                            <c:if test="${sessionScope.LOGIN_USER.roleName == 'ADMIN'}">
                                <td class="text-center">
                                    <a href="${pageContext.request.contextPath}/doctors?action=edit&id=${d.id}" class="btn btn-sm btn-outline-primary" title="Sửa"><i class="bi bi-pencil"></i></a>
                                    <a href="${pageContext.request.contextPath}/doctors?action=delete&id=${d.id}" class="btn btn-sm btn-outline-danger" onclick="return confirm('Bạn có chắc chắn muốn xóa bác sĩ này?');" title="Xóa"><i class="bi bi-trash"></i></a>
                                </td>
                            </c:if>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty doctors}">
                        <tr><td colspan="7" class="text-center py-4">Không có dữ liệu bác sĩ.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />
