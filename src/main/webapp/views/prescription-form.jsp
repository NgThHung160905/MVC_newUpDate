<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:include page="header.jsp" />
<jsp:include page="sidebar.jsp" />
<jsp:include page="topbar.jsp" />

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="h3 mb-0 text-gray-800">Kê Toa Thuốc Mới</h2>
    <a href="${pageContext.request.contextPath}/prescriptions" class="btn btn-secondary"><i class="bi bi-arrow-left"></i> Quay lại</a>
</div>

<div class="card shadow border-0 mb-4">
    <div class="card-body p-4">
        <form action="${pageContext.request.contextPath}/prescriptions" method="POST" id="prescriptionForm">
            <input type="hidden" name="isEdit" value="${prescription != null ? 'true' : 'false'}">
            <input type="hidden" name="id" value="${prescription.id}">
            
            <h5 class="text-primary border-bottom pb-2 mb-3">1. Thông tin chung</h5>
            <div class="row mb-4">
                <div class="col-md-6">
                    <label class="form-label">Chọn Bệnh nhân <span class="text-danger">*</span></label>
                    <select class="form-select" name="patientId" required>
                        <option value="">-- Chọn bệnh nhân --</option>
                        <c:forEach var="p" items="${patients}">
                            <option value="${p.id}" ${prescription != null && prescription.patientId == p.id ? 'selected' : ''}>${p.id} - ${p.name}</option>
                        </c:forEach>
                    </select>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Bác sĩ khám <span class="text-danger">*</span></label>
                    <select class="form-select" name="doctorId" required>
                        <option value="">-- Chọn bác sĩ --</option>
                        <c:forEach var="d" items="${doctors}">
                            <option value="${d.id}" ${prescription != null && prescription.doctorId == d.id ? 'selected' : ''}>${d.name} (${d.specialty})</option>
                        </c:forEach>
                    </select>
                </div>
            </div>

            <h5 class="text-primary border-bottom pb-2 mb-3">2. Chi tiết Toa thuốc</h5>
            <div class="table-responsive mb-3">
                <table class="table table-bordered" id="medicineTable">
                    <thead class="table-light">
                        <tr>
                            <th width="30%">Tên thuốc</th>
                            <th width="10%">Số lượng</th>
                            <th width="15%">Đơn vị</th>
                            <th width="35%">Cách dùng</th>
                            <th width="10%" class="text-center">Xóa</th>
                        </tr>
                    </thead>
                    <tbody id="medicineRows">
                        <c:choose>
                            <c:when test="${not empty prescription.details}">
                                <c:forEach var="detail" items="${prescription.details}">
                                    <tr>
                                        <td>
                                            <select class="form-select" name="medicineId[]" required>
                                                <option value="">-- Chọn thuốc --</option>
                                                <c:forEach var="m" items="${medicines}">
                                                    <option value="${m.id}" data-unit="${m.unit}" ${detail.medicineId == m.id ? 'selected' : ''}>${m.name}</option>
                                                </c:forEach>
                                            </select>
                                        </td>
                                        <td><input type="number" class="form-control" name="quantity[]" min="1" value="${detail.quantity}" required></td>
                                        <td><input type="text" class="form-control unit-input" name="unit[]" value="${detail.unit}" readonly></td>
                                        <td><input type="text" class="form-control" name="usage[]" value="${detail.usage}" placeholder="Sáng 1 viên, chiều 1 viên..."></td>
                                        <td class="text-center"><button type="button" class="btn btn-sm btn-danger btn-remove-row"><i class="bi bi-trash"></i></button></td>
                                    </tr>
                                </c:forEach>
                            </c:when>
                            <c:otherwise>
                                <tr>
                                    <td>
                                        <select class="form-select" name="medicineId[]" required>
                                            <option value="">-- Chọn thuốc --</option>
                                            <c:forEach var="m" items="${medicines}">
                                                <option value="${m.id}" data-unit="${m.unit}">${m.name}</option>
                                            </c:forEach>
                                        </select>
                                    </td>
                                    <td><input type="number" class="form-control" name="quantity[]" min="1" value="1" required></td>
                                    <td><input type="text" class="form-control unit-input" name="unit[]" readonly></td>
                                    <td><input type="text" class="form-control" name="usage[]" placeholder="Sáng 1 viên, chiều 1 viên..."></td>
                                    <td class="text-center"><button type="button" class="btn btn-sm btn-danger btn-remove-row"><i class="bi bi-trash"></i></button></td>
                                </tr>
                            </c:otherwise>
                        </c:choose>
                    </tbody>
                </table>
            </div>
            
            <button type="button" class="btn btn-outline-primary mb-4" id="btnAddRow"><i class="bi bi-plus-circle"></i> Thêm thuốc</button>

            <div class="mb-4">
                <label class="form-label">Lời dặn của bác sĩ</label>
                <textarea class="form-control" name="note" rows="3" placeholder="Ăn uống đầy đủ, kiêng...">${prescription != null ? prescription.note : ''}</textarea>
            </div>

            <hr>
            <button type="submit" class="btn btn-success btn-lg"><i class="bi bi-save"></i> Hoàn tất Kê toa</button>
        </form>
    </div>
</div>

<script>
    document.addEventListener('DOMContentLoaded', function() {
        const tableBody = document.getElementById('medicineRows');
        const btnAddRow = document.getElementById('btnAddRow');

        // Hàm cập nhật đơn vị tính khi chọn thuốc
        function updateUnit(selectElement) {
            const selectedOption = selectElement.options[selectElement.selectedIndex];
            const unit = selectedOption.getAttribute('data-unit');
            const row = selectElement.closest('tr');
            const unitInput = row.querySelector('.unit-input');
            unitInput.value = unit || '';
        }

        // Bắt sự kiện thay đổi select thuốc ban đầu
        tableBody.addEventListener('change', function(e) {
            if (e.target && e.target.name === 'medicineId[]') {
                updateUnit(e.target);
            }
        });

        // Bắt sự kiện xóa dòng
        tableBody.addEventListener('click', function(e) {
            if (e.target && (e.target.classList.contains('btn-remove-row') || e.target.closest('.btn-remove-row'))) {
                if (tableBody.querySelectorAll('tr').length > 1) {
                    const row = e.target.closest('tr');
                    row.remove();
                } else {
                    alert('Phải kê ít nhất 1 loại thuốc!');
                }
            }
        });

        // Thêm dòng mới
        btnAddRow.addEventListener('click', function() {
            const firstRow = tableBody.querySelector('tr');
            const newRow = firstRow.cloneNode(true);
            
            // Reset giá trị
            newRow.querySelector('select').selectedIndex = 0;
            newRow.querySelector('input[name="quantity[]"]').value = 1;
            newRow.querySelector('input[name="unit[]"]').value = '';
            newRow.querySelector('input[name="usage[]"]').value = '';
            
            tableBody.appendChild(newRow);
        });
    });
</script>

<jsp:include page="footer.jsp" />
