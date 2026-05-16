<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="header.jsp" />
<jsp:include page="sidebar.jsp" />
<jsp:include page="topbar.jsp" />

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="h3 mb-0 text-gray-800">${medicine != null ? 'Cập nhật' : 'Thêm mới'} Thuốc</h2>
    <a href="${pageContext.request.contextPath}/medicines" class="btn btn-secondary"><i class="bi bi-arrow-left"></i> Quay lại</a>
</div>

<div class="card shadow border-0">
    <div class="card-body p-4">
        <form action="${pageContext.request.contextPath}/medicines" method="POST">
            <input type="hidden" name="isEdit" value="${medicine != null ? 'true' : 'false'}">
            
            <div class="row mb-3">
                <div class="col-md-6">
                    <label class="form-label">Mã Thuốc <span class="text-danger">*</span></label>
                    <input type="text" class="form-control" name="id" value="${medicine.id}" required ${medicine != null ? 'readonly' : ''}>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Tên Thuốc <span class="text-danger">*</span></label>
                    <input type="text" class="form-control" name="name" value="${medicine.name}" required>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label class="form-label">Đơn vị tính <span class="text-danger">*</span></label>
                    <input type="text" class="form-control" name="unit" value="${medicine.unit}" placeholder="Ví dụ: Viên, Vỉ, Hộp, Chai" required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Đơn giá (VNĐ) <span class="text-danger">*</span></label>
                    <input type="number" class="form-control" name="price" value="${medicine != null ? medicine.price : '0'}" min="0" step="500" required>
                </div>
            </div>

            <div class="mb-3">
                <label class="form-label">Ghi chú (Chỉ định dùng cho bệnh gì)</label>
                <textarea class="form-control" name="note" rows="3" placeholder="Ví dụ: Dùng cho bệnh nhân viêm họng, cảm cúm...">${medicine.note}</textarea>
            </div>

            <div class="mb-4 form-check form-switch mt-4">
                <input class="form-check-input" type="checkbox" role="switch" id="activeSwitch" name="active" ${medicine == null || medicine.active ? 'checked' : ''}>
                <label class="form-check-label" for="activeSwitch">Hiệu lực (Đang sử dụng)</label>
            </div>

            <button type="submit" class="btn btn-primary"><i class="bi bi-save"></i> Lưu thông tin</button>
        </form>
    </div>
</div>

<jsp:include page="footer.jsp" />
