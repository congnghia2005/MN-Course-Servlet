package com.mncourse.context;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBcontext {

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;databaseName=MN_Course;encrypt=true;trustServerCertificate=true";
    private static final String USER = "sa";      
    private static final String PASSWORD = "123456789"; 

    public static Connection getConnection() {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException e) {
            System.out.println(" Không tìm thấy Driver SQL Server");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println(" Lỗi kết nối SQL Server");
            e.printStackTrace();
        }
        return null;
    }
}
