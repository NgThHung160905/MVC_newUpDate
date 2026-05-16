<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<jsp:include page="header.jsp" />
<jsp:include page="sidebar.jsp" />
<jsp:include page="topbar.jsp" />

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="h3 mb-0 text-gray-800">Danh sách Toa thuốc</h2>
    <a href="${pageContext.request.contextPath}/prescriptions?action=add" class="btn btn-primary"><i class="bi bi-plus-circle"></i> Kê toa mới</a>
</div>

<div class="card shadow mb-4 border-0">
    <div class="card-body p-0">
        <div class="table-responsive">
            <table class="table table-hover table-striped align-middle mb-0">
                <thead class="table-light">
                    <tr>
                        <th>Mã Toa</th>
                        <th>Bệnh nhân</th>
                        <th>Bác sĩ kê toa</th>
                        <th>Ngày kê</th>
                        <th>Ghi chú</th>
                        <th class="text-center">Thao tác</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="p" items="${prescriptions}">
                        <tr>
                            <td class="fw-bold text-primary">#${p.id}</td>
                            <td>${p.patientName}</td>
                            <td>${p.doctorName}</td>
                            <td><fmt:formatDate value="${p.date}" pattern="dd/MM/yyyy HH:mm" /></td>
                            <td>${p.note}</td>
                            <td class="text-center">
                                <a href="${pageContext.request.contextPath}/prescriptions?action=view&id=${p.id}" class="btn btn-sm btn-outline-info" title="Xem chi tiết và in"><i class="bi bi-printer"></i></a>
                                <a href="${pageContext.request.contextPath}/prescriptions?action=edit&id=${p.id}" class="btn btn-sm btn-outline-primary" title="Sửa"><i class="bi bi-pencil"></i></a>
                                <a href="${pageContext.request.contextPath}/prescriptions?action=delete&id=${p.id}" class="btn btn-sm btn-outline-danger" onclick="return confirm('Bạn có chắc chắn muốn xóa toa thuốc này?');" title="Xóa"><i class="bi bi-trash"></i></a>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty prescriptions}">
                        <tr><td colspan="6" class="text-center py-4">Chưa có dữ liệu toa thuốc.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />
