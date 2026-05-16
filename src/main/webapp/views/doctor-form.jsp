<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="header.jsp" />
<jsp:include page="sidebar.jsp" />
<jsp:include page="topbar.jsp" />

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="h3 mb-0 text-gray-800">${doctor != null ? 'Cập nhật' : 'Thêm mới'} Bác sĩ</h2>
    <a href="${pageContext.request.contextPath}/doctors" class="btn btn-secondary"><i class="bi bi-arrow-left"></i> Quay lại</a>
</div>

<div class="card shadow border-0">
    <div class="card-body p-4">
        <form action="${pageContext.request.contextPath}/doctors" method="POST">
            <input type="hidden" name="isEdit" value="${doctor != null ? 'true' : 'false'}">
            
            <div class="row mb-3">
                <div class="col-md-6">
                    <label class="form-label">Mã bác sĩ <span class="text-danger">*</span></label>
                    <input type="text" class="form-control" name="id" value="${doctor.id}" required ${doctor != null ? 'readonly' : ''}>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Họ tên <span class="text-danger">*</span></label>
                    <input type="text" class="form-control" name="name" value="${doctor.name}" required>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-4">
                    <label class="form-label">Chuyên khoa</label>
                    <input type="text" class="form-control" name="specialty" value="${doctor.specialty}">
                </div>
                <div class="col-md-4">
                    <label class="form-label">Số điện thoại</label>
                    <input type="text" class="form-control" name="phone" value="${doctor.phone}">
                </div>
                <div class="col-md-4">
                    <label class="form-label">Email</label>
                    <input type="email" class="form-control" name="email" value="${doctor.email}">
                </div>
            </div>

            <div class="mb-3">
                <label class="form-label">Địa chỉ</label>
                <textarea class="form-control" name="address" rows="3">${doctor.address}</textarea>
            </div>

            <div class="mb-4 form-check form-switch">
                <input class="form-check-input" type="checkbox" role="switch" id="activeSwitch" name="active" ${doctor == null || doctor.active ? 'checked' : ''}>
                <label class="form-check-label" for="activeSwitch">Hiệu lực (Đang làm việc)</label>
            </div>

            <button type="submit" class="btn btn-primary"><i class="bi bi-save"></i> Lưu thông tin</button>
        </form>
    </div>
</div>

<jsp:include page="footer.jsp" />
