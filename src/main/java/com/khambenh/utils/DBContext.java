package com.khambenh.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBContext {
    /* USE BELOW METHOD FOR YOUR DATABASE CONNECTION FOR BOTH SINGLE AND MULTILPE SQL SERVER INSTANCE(s)*/
    /* DO NOT EDIT THE BELOW METHOD, YOU MUST USE ONLY THIS ONE FOR YOUR DATABASE CONNECTION */
    public Connection getConnection()throws Exception {
        String url = "jdbc:sqlserver://localhost:1433;databaseName=KhamBenh;encrypt=true;trustServerCertificate=true";
        String user = "sa";
        String password = "123456";
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        return DriverManager.getConnection(url, user, password);
    }
}
