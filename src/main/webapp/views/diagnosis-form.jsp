<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="header.jsp" />
<jsp:include page="sidebar.jsp" />
<jsp:include page="topbar.jsp" />

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="h3 mb-0 text-gray-800">Thêm chuẩn đoán mới</h2>
    <a href="${pageContext.request.contextPath}/diagnosis" class="btn btn-secondary"><i class="bi bi-arrow-left"></i> Quay lại</a>
</div>

<div class="card shadow border-0">
    <div class="card-body p-4">
        <form action="${pageContext.request.contextPath}/diagnosis" method="POST">
            <input type="hidden" name="isEdit" value="${diagnosis != null ? 'true' : 'false'}">
            <input type="hidden" name="id" value="${diagnosis.id}">
            
            <div class="row mb-3">
                <div class="col-md-6">
                    <label class="form-label">Chọn Bệnh nhân <span class="text-danger">*</span></label>
                    <select class="form-select" name="patientId" required>
                        <option value="">-- Chọn bệnh nhân --</option>
                        <c:forEach var="p" items="${patients}">
                            <option value="${p.id}" ${diagnosis != null && diagnosis.patientId == p.id ? 'selected' : ''}>${p.id} - ${p.name}</option>
                        </c:forEach>
                    </select>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Bác sĩ khám <span class="text-danger">*</span></label>
                    <select class="form-select" name="doctorId" required>
                        <option value="">-- Chọn bác sĩ --</option>
                        <c:forEach var="d" items="${doctors}">
                            <option value="${d.id}" ${diagnosis != null && diagnosis.doctorId == d.id ? 'selected' : ''}>${d.name} (${d.specialty})</option>
                        </c:forEach>
                    </select>
                </div>
            </div>

            <div class="mb-4">
                <label class="form-label">Kết luận chuẩn đoán <span class="text-danger">*</span></label>
                <textarea class="form-control" name="diagnosis" rows="4" required placeholder="Nhập chi tiết chuẩn đoán bệnh...">${diagnosis != null ? diagnosis.diagnosis : ''}</textarea>
            </div>

            <button type="submit" class="btn btn-primary"><i class="bi bi-save"></i> Lưu chuẩn đoán</button>
        </form>
    </div>
</div>

<jsp:include page="footer.jsp" />
