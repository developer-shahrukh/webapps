package com.thinking.machines;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.net.*;
public class bbb extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletRespopnse response)
{
try
{
String name=request.getParameter("name");
String city=request.getParameter("city");
System.out.pritln("Data Arrived");
System.out.pritln("Name : "+name);
System.out.pritln("City :"+city):
PrintWrite pw=response.getWriter();
response.setContentType("text/html");
pw.println("<!DOCTYPE HTML>");
pw.println("<html lang='en'>");
pw.println("<head>");
pw.println("<meta charset='utf-8'>");
pw.println("<title>Third Application</title>");
pw.println("</head>");
pw.println("<body>");
pw.println("Data Saved<br>");
pw.println("Name : "+name+"<br>");
pw.println("City : "+city+"<br>");


pw.println("</body>");
pw.println("</html>");
}catch(Exception e)
{
System.out.println(e);
}
}
}