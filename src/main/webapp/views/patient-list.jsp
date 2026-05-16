<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="header.jsp" />
<jsp:include page="sidebar.jsp" />
<jsp:include page="topbar.jsp" />

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="h3 mb-0 text-gray-800">Danh sách Bệnh nhân</h2>
    <a href="${pageContext.request.contextPath}/patients?action=add" class="btn btn-primary"><i class="bi bi-plus-circle"></i> Thêm mới</a>
</div>

<div class="card shadow mb-4 border-0">
    <div class="card-body p-0">
        <div class="table-responsive">
            <table class="table table-hover table-striped align-middle mb-0">
                <thead class="table-light">
                    <tr>
                        <th>Mã BN</th>
                        <th>Họ tên</th>
                        <th>Giới tính</th>
                        <th>Ngày sinh</th>
                        <th>Điện thoại</th>
                        <th>Trạng thái</th>
                        <th class="text-center">Thao tác</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="p" items="${patients}">
                        <tr>
                            <td>${p.id}</td>
                            <td class="fw-bold">${p.name}</td>
                            <td>${p.gender}</td>
                            <td>${p.dob}</td>
                            <td>${p.phone}</td>
                            <td>
                                <c:if test="${p.active}"><span class="badge bg-success">Đang điều trị</span></c:if>
                                <c:if test="${!p.active}"><span class="badge bg-secondary">Đã xóa</span></c:if>
                            </td>
                            <td class="text-center">
                                <a href="${pageContext.request.contextPath}/patients?action=edit&id=${p.id}" class="btn btn-sm btn-outline-primary" title="Sửa"><i class="bi bi-pencil"></i></a>
                                <a href="${pageContext.request.contextPath}/patients?action=delete&id=${p.id}" class="btn btn-sm btn-outline-danger" onclick="return confirm('Bạn có chắc chắn muốn xóa bệnh nhân này?');" title="Xóa"><i class="bi bi-trash"></i></a>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty patients}">
                        <tr><td colspan="7" class="text-center py-4">Không có dữ liệu bệnh nhân.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />
