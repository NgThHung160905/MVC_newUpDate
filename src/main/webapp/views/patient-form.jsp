<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="header.jsp" />
<jsp:include page="sidebar.jsp" />
<jsp:include page="topbar.jsp" />

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="h3 mb-0 text-gray-800">${patient != null ? 'Cập nhật' : 'Thêm mới'} Bệnh nhân</h2>
    <a href="${pageContext.request.contextPath}/patients" class="btn btn-secondary"><i class="bi bi-arrow-left"></i> Quay lại</a>
</div>

<div class="card shadow border-0">
    <div class="card-body p-4">
        <form action="${pageContext.request.contextPath}/patients" method="POST">
            <input type="hidden" name="isEdit" value="${patient != null ? 'true' : 'false'}">
            
            <div class="row mb-3">
                <div class="col-md-6">
                    <label class="form-label">Mã bệnh nhân <span class="text-danger">*</span></label>
                    <input type="text" class="form-control" name="id" value="${patient.id}" required ${patient != null ? 'readonly' : ''}>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Họ tên <span class="text-danger">*</span></label>
                    <input type="text" class="form-control" name="name" value="${patient.name}" required>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-4">
                    <label class="form-label">Giới tính</label>
                    <select class="form-select" name="gender">
                        <option value="Nam" ${patient.gender == 'Nam' ? 'selected' : ''}>Nam</option>
                        <option value="Nữ" ${patient.gender == 'Nữ' ? 'selected' : ''}>Nữ</option>
                    </select>
                </div>
                <div class="col-md-4">
                    <label class="form-label">Ngày sinh</label>
                    <input type="date" class="form-control" name="dob" value="${patient.dob}">
                </div>
                <div class="col-md-4">
                    <label class="form-label">CCCD</label>
                    <input type="text" class="form-control" name="cccd" value="${patient.cccd}">
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label class="form-label">Số điện thoại</label>
                    <input type="text" class="form-control" name="phone" value="${patient.phone}">
                </div>
                <div class="col-md-6">
                    <label class="form-label">Email</label>
                    <input type="email" class="form-control" name="email" value="${patient.email}">
                </div>
            </div>

            <div class="mb-3">
                <label class="form-label">Địa chỉ</label>
                <textarea class="form-control" name="address" rows="3">${patient.address}</textarea>
            </div>

            <div class="mb-4 form-check form-switch">
                <input class="form-check-input" type="checkbox" role="switch" id="activeSwitch" name="active" ${patient == null || patient.active ? 'checked' : ''}>
                <label class="form-check-label" for="activeSwitch">Hiệu lực (Đang điều trị)</label>
            </div>

            <button type="submit" class="btn btn-primary"><i class="bi bi-save"></i> Lưu thông tin</button>
        </form>
    </div>
</div>

<jsp:include page="footer.jsp" />
