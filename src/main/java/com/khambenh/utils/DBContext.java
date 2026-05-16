package com.khambenh.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBContext {
    /* USE BELOW METHOD FOR YOUR DATABASE CONNECTION FOR BOTH SINGLE AND MULTILPE SQL SERVER INSTANCE(s)*/
    /* DO NOT EDIT THE BELOW METHOD, YOU MUST USE ONLY THIS ONE FOR YOUR DATABASE CONNECTION */
    // Hàm mở kết nối đến CSDL SQL Server
    public Connection getConnection()throws Exception {
        // Chuỗi kết nối: Chỉ định IP máy chủ (localhost), Cổng (1433), và Tên Database (KhamBenh)
        // encrypt=true;trustServerCertificate=true dùng để bỏ qua lỗi chứng chỉ bảo mật của SQL Server
        String url = "jdbc:sqlserver://localhost:1433;databaseName=KhamBenh;encrypt=true;trustServerCertificate=true";
        String user = "sa";       // Tên tài khoản đăng nhập SQL Server (sa = System Administrator)
        String password = "123456"; // Mật khẩu của tài khoản sa
        
        // Tải thư viện JDBC Driver của Microsoft SQL Server vào bộ nhớ
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        
        // Thực hiện kết nối và trả về đối tượng Connection cho các hàm DAO sử dụng
        return DriverManager.getConnection(url, user, password);
    }
}
