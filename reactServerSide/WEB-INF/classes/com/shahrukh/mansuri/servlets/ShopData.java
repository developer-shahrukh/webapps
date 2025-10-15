package com.shahrukh.mansuri.servlets;
import javax.servlet.*;
import javax.servlet.http.*;
import com.shahrukh.mansuri.dao.*;
import com.shahrukh.mansuri.dto.*;
import java.util.*;
import java.sql.*;
import java.io.*;
import com.google.gson.*;
public class ShopData extends HttpServlet
{
    public void doGet(HttpServletRequest request,HttpServletResponse response)
    {
	System.out.println("Request Arrived");
        Connection connection=null;
        try
        {
            PrintWriter pw=response.getWriter();
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");

            List<ShopDTO> shops;
            shops=new LinkedList<>();
            connection=DAOConnection.getConnection();
            Statement statement;
            statement=connection.createStatement();
            ResultSet resultSet;
            ShopDTO shopDTO;
            resultSet=statement.executeQuery("select * from shop");
            while(resultSet.next())
            {
                int licence=resultSet.getInt("licence");
                String name=resultSet.getString("name").trim();
                String type=resultSet.getString("type").trim();
                shopDTO=new ShopDTO();
                shopDTO.setLicenceNumber(licence);
                shopDTO.setName(name);
                shopDTO.setType(type);
                shops.add(shopDTO);
            }
            resultSet.close();
            statement.close();
            connection.close();
            Gson gson=new Gson();
            String jsonString=gson.toJson(shops);
            pw.print(jsonString);
            pw.flush();

        }catch(Exception exception)
        {
            System.out.println(exception);
        }
    }
}