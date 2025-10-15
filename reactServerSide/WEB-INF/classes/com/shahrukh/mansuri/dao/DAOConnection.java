package com.shahrukh.mansuri.dao;
import java.sql.*;
public class DAOConnection
{
    private DAOConnection(){}
    public static Connection getConnection() throws DAOException
    {
        Connection connection=null;
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/hrdb","hr","hr");
        }catch(Exception exception)
        {
            System.out.println(exception);
        }
        return connection;
    }
}

