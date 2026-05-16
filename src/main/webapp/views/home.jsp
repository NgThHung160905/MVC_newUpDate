<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<jsp:include page="header.jsp" />
<jsp:include page="sidebar.jsp" />
<jsp:include page="topbar.jsp" />

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="h3 mb-0 text-gray-800">Dashboard Tổng Quan</h2>
    <p class="mb-0 text-muted">Chào Mừng Trở Lại, ${sessionScope.LOGIN_USER.fullname}</p>
</div>

<div class="row">
    <!-- Bệnh nhân -->
    <div class="col-xl-3 col-md-6 mb-4">
        <div class="card stat-card border-left-primary h-100 py-2">
            <div class="card-body">
                <div class="row no-gutters align-items-center">
                    <div class="col mr-2">
                        <div class="text-xs font-weight-bold text-primary text-uppercase mb-1">Tổng bệnh nhân</div>
                        <div class="h3 mb-0 font-weight-bold text-gray-800">${totalPatients}</div>
                    </div>
                    <div class="col-auto">
                        <i class="bi bi-people stat-icon text-primary"></i>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Bác sĩ -->
    <div class="col-xl-3 col-md-6 mb-4">
        <div class="card stat-card border-left-success h-100 py-2">
            <div class="card-body">
                <div class="row no-gutters align-items-center">
                    <div class="col mr-2">
                        <div class="text-xs font-weight-bold text-success text-uppercase mb-1">Tổng bác sĩ</div>
                        <div class="h3 mb-0 font-weight-bold text-gray-800">${totalDoctors}</div>
                    </div>
                    <div class="col-auto">
                        <i class="bi bi-person-badge stat-icon text-success"></i>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Toa thuốc -->
    <div class="col-xl-3 col-md-6 mb-4">
        <div class="card stat-card border-left-info h-100 py-2">
            <div class="card-body">
                <div class="row no-gutters align-items-center">
                    <div class="col mr-2">
                        <div class="text-xs font-weight-bold text-info text-uppercase mb-1">Toa thuốc đã kê</div>
                        <div class="h3 mb-0 font-weight-bold text-gray-800">${totalPrescriptions}</div>
                    </div>
                    <div class="col-auto">
                        <i class="bi bi-file-earmark-medical stat-icon text-info"></i>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Thuốc -->
    <div class="col-xl-3 col-md-6 mb-4">
        <div class="card stat-card border-left-warning h-100 py-2">
            <div class="card-body">
                <div class="row no-gutters align-items-center">
                    <div class="col mr-2">
                        <div class="text-xs font-weight-bold text-warning text-uppercase mb-1">Số loại thuốc</div>
                        <div class="h3 mb-0 font-weight-bold text-gray-800">${totalMedicines}</div>
                    </div>
                    <div class="col-auto">
                        <i class="bi bi-capsule stat-icon text-warning"></i>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<div class="row mt-4">
    <div class="col-12">
        <div class="card shadow-sm border-0">
            <div class="card-header bg-white">
                <h6 class="m-0 font-weight-bold text-primary"><i class="bi bi-info-circle"></i> Thông báo hệ thống</h6>
            </div>
            <div class="card-body">
                <p>Đây là phiên bản demo của Hệ thống Quản lý Khám Bệnh sử dụng mô hình MVC Java Servlet, JSP và JDBC kết nối với SQL Server.</p>
                <ul>
                    <li>Giao diện sử dụng Bootstrap 5.</li>
                    <li>Có phân quyền cơ bản (Admin, Doctor, Receptionist).</li>
                </ul>
            </div>
        </div>
    </div>
</div>

<jsp:include page="footer.jsp" />
