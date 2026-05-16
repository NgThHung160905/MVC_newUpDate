<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="header.jsp" />
<jsp:include page="sidebar.jsp" />
<jsp:include page="topbar.jsp" />

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="h3 mb-0 text-gray-800">Lịch sử Chuẩn đoán</h2>
    <a href="${pageContext.request.contextPath}/diagnosis?action=add" class="btn btn-primary"><i class="bi bi-plus-circle"></i> Thêm chuẩn đoán mới</a>
</div>

<div class="card shadow mb-4 border-0">
    <div class="card-body p-0">
        <div class="table-responsive">
            <table class="table table-hover table-striped align-middle mb-0">
                <thead class="table-light">
                    <tr>
                        <th>ID</th>
                        <th>Bệnh nhân</th>
                        <th>Chuẩn đoán</th>
                        <th>Bác sĩ thực hiện</th>
                        <th>Ngày khám</th>
                        <th class="text-center">Thao tác</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="d" items="${diagnoses}">
                        <tr>
                            <td>#${d.id}</td>
                            <td class="fw-bold">${d.patientName} <br><small class="text-muted">${d.patientId}</small></td>
                            <td>${d.diagnosis}</td>
                            <td>${d.doctorName}</td>
                            <td>${d.date}</td>
                            <td class="text-center">
                                <a href="${pageContext.request.contextPath}/diagnosis?action=edit&id=${d.id}" class="btn btn-sm btn-outline-primary" title="Sửa"><i class="bi bi-pencil"></i></a>
                                <a href="${pageContext.request.contextPath}/diagnosis?action=delete&id=${d.id}" class="btn btn-sm btn-outline-danger" onclick="return confirm('Bạn có chắc chắn muốn xóa chuẩn đoán này?');" title="Xóa"><i class="bi bi-trash"></i></a>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty diagnoses}">
                        <tr><td colspan="6" class="text-center py-4">Chưa có dữ liệu chuẩn đoán.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />
