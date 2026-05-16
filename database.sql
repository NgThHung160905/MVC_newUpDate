USE master;
GO

IF NOT EXISTS(SELECT * FROM sys.databases WHERE name = 'KhamBenh')
BEGIN
    CREATE DATABASE KhamBenh;
END
GO

USE KhamBenh;
GO

-- 1. KhamBenh_Role
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[KhamBenh_Role]') AND type in (N'U'))
BEGIN
CREATE TABLE KhamBenh_Role (
    RoleID INT IDENTITY(1,1) PRIMARY KEY,
    RoleName NVARCHAR(50) NOT NULL,
    Description NVARCHAR(250)
);
END
GO

-- 2. KhamBenh_User
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[KhamBenh_User]') AND type in (N'U'))
BEGIN
CREATE TABLE KhamBenh_User (
    UserID INT IDENTITY(1,1) PRIMARY KEY,
    Username VARCHAR(50) NOT NULL UNIQUE,
    Password VARCHAR(100) NOT NULL,
    Fullname NVARCHAR(100) NOT NULL,
    Email VARCHAR(100),
    Status BIT DEFAULT 1
);
END
GO

-- 3. KhamBenh_User_Role
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[KhamBenh_User_Role]') AND type in (N'U'))
BEGIN
CREATE TABLE KhamBenh_User_Role (
    UserID INT NOT NULL,
    RoleID INT NOT NULL,
    PRIMARY KEY (UserID, RoleID),
    FOREIGN KEY (UserID) REFERENCES KhamBenh_User(UserID),
    FOREIGN KEY (RoleID) REFERENCES KhamBenh_Role(RoleID)
);
END
GO

-- 4. Danhsachbenhnhan
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[Danhsachbenhnhan]') AND type in (N'U'))
BEGIN
CREATE TABLE Danhsachbenhnhan (
    Mabenhnhan VARCHAR(20) PRIMARY KEY,
    Tenbenhnhan NVARCHAR(100) NOT NULL,
    Gioitinh NVARCHAR(10),
    Ngaysinh DATE,
    Diachi NVARCHAR(250),
    Sodienthoai VARCHAR(15),
    CCCD VARCHAR(20),
    Email VARCHAR(100),
    Ngaytao DATETIME DEFAULT GETDATE(),
    UserCreate VARCHAR(50),
    UserUpdate VARCHAR(50),
    DateUpdate DATETIME,
    Hieuluc BIT DEFAULT 1
);
END
GO

-- 5. DanhsachBacSi
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[DanhsachBacSi]') AND type in (N'U'))
BEGIN
CREATE TABLE DanhsachBacSi (
    MABACSI VARCHAR(20) PRIMARY KEY,
    TenBacSi NVARCHAR(100) NOT NULL,
    ChuyenKhoa NVARCHAR(100),
    Sodienthoai VARCHAR(15),
    Email VARCHAR(100),
    Diachi NVARCHAR(250),
    UserCreate VARCHAR(50),
    DateCreate DATETIME DEFAULT GETDATE(),
    UserUpdate VARCHAR(50),
    DateUpdate DATETIME,
    Hieuluc BIT DEFAULT 1
);
END
GO

-- 6. Danhmucphongkham
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[Danhmucphongkham]') AND type in (N'U'))
BEGIN
CREATE TABLE Danhmucphongkham (
    MaPhong VARCHAR(20) PRIMARY KEY,
    TenPhong NVARCHAR(100) NOT NULL,
    MoTa NVARCHAR(250),
    Hieuluc BIT DEFAULT 1,
    UserCreate VARCHAR(50),
    DateCreate DATETIME DEFAULT GETDATE(),
    UserUpdate VARCHAR(50),
    DateUpdate DATETIME
);
END
GO

-- 7. Chuandoanbenh
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[Chuandoanbenh]') AND type in (N'U'))
BEGIN
CREATE TABLE Chuandoanbenh (
    ID INT IDENTITY(1,1) PRIMARY KEY,
    Mabenhnhan VARCHAR(20) NOT NULL,
    Chuandoan NVARCHAR(500),
    MABACSI VARCHAR(20),
    Ngay DATETIME DEFAULT GETDATE(),
    MabsModify VARCHAR(20),
    Ngaymodify DATETIME,
    FOREIGN KEY (Mabenhnhan) REFERENCES Danhsachbenhnhan(Mabenhnhan),
    FOREIGN KEY (MABACSI) REFERENCES DanhsachBacSi(MABACSI)
);
END
GO

-- 8. ToaThuoc
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[ToaThuoc]') AND type in (N'U'))
BEGIN
CREATE TABLE ToaThuoc (
    MaToaThuoc VARCHAR(20) PRIMARY KEY,
    Mabenhnhan VARCHAR(20) NOT NULL,
    MABACSI VARCHAR(20) NOT NULL,
    NgayKe DATETIME DEFAULT GETDATE(),
    Ghichu NVARCHAR(500),
    UserCreate VARCHAR(50),
    DateCreate DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (Mabenhnhan) REFERENCES Danhsachbenhnhan(Mabenhnhan),
    FOREIGN KEY (MABACSI) REFERENCES DanhsachBacSi(MABACSI)
);
END
GO

-- 9. CongTySanXuat
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[CongTySanXuat]') AND type in (N'U'))
BEGIN
CREATE TABLE CongTySanXuat (
    iD_CTY VARCHAR(20) PRIMARY KEY,
    Congtysx NVARCHAR(100) NOT NULL,
    TenCongty NVARCHAR(200),
    UserCreate VARCHAR(50),
    DateCreate DATETIME DEFAULT GETDATE(),
    UserUpdate VARCHAR(50),
    DateUpdate DATETIME,
    Hieuluc BIT DEFAULT 1
);
END
GO

-- 10. LoaiThuoc
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[LoaiThuoc]') AND type in (N'U'))
BEGIN
CREATE TABLE LoaiThuoc (
    MaLoaiThuoc VARCHAR(20) PRIMARY KEY,
    TenLoaiThuoc NVARCHAR(100) NOT NULL,
    Ghichu NVARCHAR(250)
);
END
GO

-- 11. Donvitinh
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[Donvitinh]') AND type in (N'U'))
BEGIN
CREATE TABLE Donvitinh (
    MaDVT VARCHAR(20) PRIMARY KEY,
    TenDVT NVARCHAR(50) NOT NULL
);
END
GO

-- 12. TenThuoc
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[TenThuoc]') AND type in (N'U'))
BEGIN
CREATE TABLE TenThuoc (
    MaThuoc VARCHAR(20) PRIMARY KEY,
    TenThuoc NVARCHAR(150) NOT NULL,
    LoaiThuoc VARCHAR(20),
    CongTySX VARCHAR(20),
    GiaThuoc DECIMAL(18,2),
    Donvitinh VARCHAR(20),
    Hieuluc BIT DEFAULT 1,
    FOREIGN KEY (LoaiThuoc) REFERENCES LoaiThuoc(MaLoaiThuoc),
    FOREIGN KEY (CongTySX) REFERENCES CongTySanXuat(iD_CTY),
    FOREIGN KEY (Donvitinh) REFERENCES Donvitinh(MaDVT)
);
END
GO

-- 13. ToaThuoc_CT
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[ToaThuoc_CT]') AND type in (N'U'))
BEGIN
CREATE TABLE ToaThuoc_CT (
    ID INT IDENTITY(1,1) PRIMARY KEY,
    MaToaThuoc VARCHAR(20) NOT NULL,
    MaThuoc VARCHAR(20) NOT NULL,
    Soluong INT NOT NULL,
    Donvitinh VARCHAR(20),
    CachDung NVARCHAR(250),
    FOREIGN KEY (MaToaThuoc) REFERENCES ToaThuoc(MaToaThuoc),
    FOREIGN KEY (MaThuoc) REFERENCES TenThuoc(MaThuoc)
);
END
GO

-- 14. Loaibenh
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[Loaibenh]') AND type in (N'U'))
BEGIN
CREATE TABLE Loaibenh (
    MaLoaiBenh VARCHAR(20) PRIMARY KEY,
    TenLoaiBenh NVARCHAR(150) NOT NULL,
    MoTa NVARCHAR(500)
);
END
GO

-- 15. Danhmucnhanvien
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[Danhmucnhanvien]') AND type in (N'U'))
BEGIN
CREATE TABLE Danhmucnhanvien (
    MaNhanVien VARCHAR(20) PRIMARY KEY,
    TenNhanVien NVARCHAR(100) NOT NULL,
    ChucVu NVARCHAR(50),
    SoDienThoai VARCHAR(15),
    Email VARCHAR(100),
    DiaChi NVARCHAR(250),
    Hieuluc BIT DEFAULT 1
);
END
GO

-- 16. KhamBenh_Page
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[KhamBenh_Page]') AND type in (N'U'))
BEGIN
CREATE TABLE KhamBenh_Page (
    PageID INT IDENTITY(1,1) PRIMARY KEY,
    PageName NVARCHAR(100) NOT NULL,
    Url VARCHAR(250)
);
END
GO

-- 17. KhamBenh_User_Page
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[KhamBenh_User_Page]') AND type in (N'U'))
BEGIN
CREATE TABLE KhamBenh_User_Page (
    UserID INT NOT NULL,
    PageID INT NOT NULL,
    PRIMARY KEY (UserID, PageID),
    FOREIGN KEY (UserID) REFERENCES KhamBenh_User(UserID),
    FOREIGN KEY (PageID) REFERENCES KhamBenh_Page(PageID)
);
END
GO

-- 18. KhamBenh_Menu
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[KhamBenh_Menu]') AND type in (N'U'))
BEGIN
CREATE TABLE KhamBenh_Menu (
    MenuID INT IDENTITY(1,1) PRIMARY KEY,
    MenuName NVARCHAR(100) NOT NULL,
    Url VARCHAR(250),
    Icon VARCHAR(50),
    ParentID INT NULL,
    FOREIGN KEY (ParentID) REFERENCES KhamBenh_Menu(MenuID)
);
END
GO

-- 19. KhamBenh_Template
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[KhamBenh_Template]') AND type in (N'U'))
BEGIN
CREATE TABLE KhamBenh_Template (
    TemplateID INT IDENTITY(1,1) PRIMARY KEY,
    TemplateName NVARCHAR(100),
    FilePath VARCHAR(250)
);
END
GO

-- 20. TaDuoc
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[TaDuoc]') AND type in (N'U'))
BEGIN
CREATE TABLE TaDuoc (
    MaTaDuoc VARCHAR(20) PRIMARY KEY,
    TenTaDuoc NVARCHAR(150) NOT NULL,
    Ghichu NVARCHAR(250)
);
END
GO

-- DỮ LIỆU MẪU (SAMPLE DATA)
-- Chỉ insert nếu bảng chưa có dữ liệu
IF NOT EXISTS (SELECT 1 FROM KhamBenh_Role)
BEGIN
    INSERT INTO KhamBenh_Role(RoleName, Description) VALUES ('ADMIN', 'Administrator'), ('DOCTOR', 'Doctor'), ('RECEPTIONIST', 'Receptionist');
END
GO

IF NOT EXISTS (SELECT 1 FROM KhamBenh_User)
BEGIN
    -- Password mặc định: 123456
    INSERT INTO KhamBenh_User(Username, Password, Fullname, Email, Status) VALUES ('admin', '123456', 'System Admin', 'admin@khambenh.com', 1);
    INSERT INTO KhamBenh_User(Username, Password, Fullname, Email, Status) VALUES ('doctor1', '123456', 'Dr. Smith', 'smith@khambenh.com', 1);
    INSERT INTO KhamBenh_User(Username, Password, Fullname, Email, Status) VALUES ('nhanvien', '123456', 'Nguyen Van NV', 'nv@khambenh.com', 1);
    
    INSERT INTO KhamBenh_User_Role(UserID, RoleID) VALUES (1, 1), (2, 2), (3, 3);
END
GO

IF NOT EXISTS (SELECT 1 FROM Danhsachbenhnhan)
BEGIN
    INSERT INTO Danhsachbenhnhan(Mabenhnhan, Tenbenhnhan, Gioitinh, Ngaysinh, Diachi, Sodienthoai) 
    VALUES ('BN001', N'Nguyễn Văn A', N'Nam', '1990-01-01', N'Hà Nội', '0901234567');
    INSERT INTO Danhsachbenhnhan(Mabenhnhan, Tenbenhnhan, Gioitinh, Ngaysinh, Diachi, Sodienthoai) 
    VALUES ('BN002', N'Trần Thị B', N'Nữ', '1995-05-15', N'TP HCM', '0987654321');
END
GO

IF NOT EXISTS (SELECT 1 FROM DanhsachBacSi)
BEGIN
    INSERT INTO DanhsachBacSi(MABACSI, TenBacSi, ChuyenKhoa, Sodienthoai) 
    VALUES ('BS001', N'Lê Văn C', N'Nội khoa', '0912345678');
    INSERT INTO DanhsachBacSi(MABACSI, TenBacSi, ChuyenKhoa, Sodienthoai) 
    VALUES ('BS002', N'Phạm Thị D', N'Ngoại khoa', '0923456789');
END
GO

IF NOT EXISTS (SELECT 1 FROM Danhmucphongkham)
BEGIN
    INSERT INTO Danhmucphongkham(MaPhong, TenPhong, MoTa) VALUES ('P01', N'Phòng khám Nội 1', N'Tầng 1');
    INSERT INTO Danhmucphongkham(MaPhong, TenPhong, MoTa) VALUES ('P02', N'Phòng khám Ngoại 1', N'Tầng 2');
END
GO

IF NOT EXISTS (SELECT 1 FROM LoaiThuoc)
BEGIN
    INSERT INTO LoaiThuoc(MaLoaiThuoc, TenLoaiThuoc) VALUES ('LT01', N'Kháng sinh'), ('LT02', N'Giảm đau, hạ sốt'), ('LT03', N'Vitamin');
END
GO

IF NOT EXISTS (SELECT 1 FROM Donvitinh)
BEGIN
    INSERT INTO Donvitinh(MaDVT, TenDVT) VALUES ('VIEN', N'Viên'), ('HOP', N'Hộp'), ('CHAI', N'Chai'), ('VI', N'Vỉ');
END
GO

IF NOT EXISTS (SELECT 1 FROM CongTySanXuat)
BEGIN
    INSERT INTO CongTySanXuat(iD_CTY, Congtysx, TenCongty) VALUES ('CTY01', N'Dược Hậu Giang', N'Công ty Cổ phần Dược Hậu Giang');
    INSERT INTO CongTySanXuat(iD_CTY, Congtysx, TenCongty) VALUES ('CTY02', N'Traphaco', N'Công ty Cổ phần Traphaco');
END
GO

IF NOT EXISTS (SELECT 1 FROM TenThuoc)
BEGIN
    INSERT INTO TenThuoc(MaThuoc, TenThuoc, LoaiThuoc, CongTySX, GiaThuoc, Donvitinh) 
    VALUES ('T001', N'Paracetamol 500mg', 'LT02', 'CTY01', 5000, 'VIEN');
    INSERT INTO TenThuoc(MaThuoc, TenThuoc, LoaiThuoc, CongTySX, GiaThuoc, Donvitinh) 
    VALUES ('T002', N'Amoxicillin 500mg', 'LT01', 'CTY01', 10000, 'VIEN');
    INSERT INTO TenThuoc(MaThuoc, TenThuoc, LoaiThuoc, CongTySX, GiaThuoc, Donvitinh) 
    VALUES ('T003', N'Vitamin C 1000mg', 'LT03', 'CTY02', 20000, 'HOP');
END
GO

IF NOT EXISTS (SELECT 1 FROM Chuandoanbenh)
BEGIN
    INSERT INTO Chuandoanbenh(Mabenhnhan, Chuandoan, MABACSI) VALUES ('BN001', N'Viêm họng cấp', 'BS001');
END
GO

IF NOT EXISTS (SELECT 1 FROM ToaThuoc)
BEGIN
    INSERT INTO ToaThuoc(MaToaThuoc, Mabenhnhan, MABACSI, Ghichu) VALUES ('TOA001', 'BN001', 'BS001', N'Uống nhiều nước, kiêng đồ lạnh');
END
GO

IF NOT EXISTS (SELECT 1 FROM ToaThuoc_CT)
BEGIN
    INSERT INTO ToaThuoc_CT(MaToaThuoc, MaThuoc, Soluong, Donvitinh, CachDung) VALUES ('TOA001', 'T001', 10, 'VIEN', N'Ngày 2 lần, mỗi lần 1 viên sau ăn');
    INSERT INTO ToaThuoc_CT(MaToaThuoc, MaThuoc, Soluong, Donvitinh, CachDung) VALUES ('TOA001', 'T002', 14, 'VIEN', N'Ngày 2 lần, mỗi lần 1 viên sau ăn');
END
GO
