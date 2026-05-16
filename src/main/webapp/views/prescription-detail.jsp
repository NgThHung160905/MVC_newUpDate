<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<jsp:include page="header.jsp" />
<jsp:include page="sidebar.jsp" />
<jsp:include page="topbar.jsp" />

<div class="d-flex justify-content-between align-items-center mb-4 d-print-none">
    <h2 class="h3 mb-0 text-gray-800">Chi tiết Toa thuốc</h2>
    <div>
        <button onclick="window.print()" class="btn btn-primary"><i class="bi bi-printer"></i> In toa thuốc</button>
        <a href="${pageContext.request.contextPath}/prescriptions" class="btn btn-secondary"><i class="bi bi-arrow-left"></i> Quay lại</a>
    </div>
</div>

<div class="card shadow border-0" id="printArea">
    <div class="card-body p-5">
        <div class="text-center mb-5">
            <h2 class="text-primary fw-bold">PHÒNG KHÁM CLINIC CARE</h2>
            <p class="mb-0">Địa chỉ: "Hãy sửa ở mục prescription-detail.jsp"</p>
            <p>Điện thoại: "Hãy sửa ở mục prescription-detail.jsp"</p>
            <hr width="50%" class="mx-auto border-dark">
            <h3 class="mt-4 fw-bold">TOA THUỐC</h3>
            <p>Mã toa: <strong>${prescription.id}</strong></p>
        </div>

        <div class="row mb-4">
            <div class="col-sm-6">
                <p><strong>Bệnh nhân:</strong> ${prescription.patientName} (${prescription.patientId})</p>
                <p><strong>Bác sĩ khám:</strong> ${prescription.doctorName}</p>
            </div>
            <div class="col-sm-6 text-sm-end">
                <p><strong>Ngày kê:</strong> <fmt:formatDate value="${prescription.date}" pattern="dd/MM/yyyy HH:mm" /></p>
            </div>
        </div>

        <h5 class="mb-3 fw-bold">Chỉ định thuốc:</h5>
        <table class="table table-bordered border-dark text-dark">
            <thead class="table-light border-dark">
                <tr>
                    <th width="5%" class="text-center">STT</th>
                    <th width="35%">Tên thuốc</th>
                    <th width="10%" class="text-center">SL</th>
                    <th width="10%" class="text-center">Đơn vị</th>
                    <th width="40%">Cách dùng</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="detail" items="${prescription.details}" varStatus="status">
                    <tr>
                        <td class="text-center">${status.index + 1}</td>
                        <td class="fw-bold">${detail.medicineName}</td>
                        <td class="text-center">${detail.quantity}</td>
                        <td class="text-center">${detail.unit}</td>
                        <td>${detail.usage}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

        <div class="mt-4">
            <p><strong>Lời dặn của bác sĩ:</strong> ${prescription.note}</p>
        </div>

        <div class="row mt-5 pt-4">
            <div class="col-6 text-center">
                <p><strong>Người bệnh</strong></p>
                <p class="text-muted mt-5 pt-3">(Ký và ghi rõ họ tên)</p>
            </div>
            <div class="col-6 text-center">
                <p><strong>Bác sĩ điều trị</strong></p>
                <p class="text-muted mt-5 pt-3">(Ký và ghi rõ họ tên)</p>
            </div>
        </div>
    </div>
</div>

<style>
    @media print {
        body * {
            visibility: hidden;
        }
        #printArea, #printArea * {
            visibility: visible;
        }
        #printArea {
            position: absolute;
            left: 0;
            top: 0;
            width: 100%;
        }
        .card { border: none !important; box-shadow: none !important; }
        .sidebar, .top-navbar { display: none !important; }
    }
</style>

<jsp:include page="footer.jsp" />
