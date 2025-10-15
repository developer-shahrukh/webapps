package com.thinking.machines.debtors.dao;
import java.sql.*;
import com.thinking.machines.debtors.exception.*;
public class DAOConnection
{
    private DAOConnection(){}
    public Connection static getConnection() throw DAOException
    {
        Connection connection=null;
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection=DriverManager.getConnection("jdbc:mysql://localhost:3306:debtorsdb","debtors","debtors");
        }catch(Exception exception)
        {
            System.out.println(exception.getMessage);
        }
        return connection;
    }
}