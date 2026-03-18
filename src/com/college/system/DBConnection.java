package com.college.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection 
{

    private static final String URL = "jdbc:mysql://localhost:3306/college_management";
    private static final String USER = "root";
    private static final String PASSWORD = "your_mysql_password";; 

    public static Connection getConnection() 
    {
        Connection conn = null;
        try 
        {   
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
        } 
        catch (ClassNotFoundException | SQLException e) 
        {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
        return conn;
    }
}