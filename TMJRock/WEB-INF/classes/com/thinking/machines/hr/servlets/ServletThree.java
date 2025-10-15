package com.thinking.machines.hr.servlets;
import com.thinking.machines.hr.dl.*;
import com.google.gson.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
public class ServletThree extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED);
}catch(Exception e)
{
// do nothing
}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
System.out.println("Servlet got invoked");
try
{
System.out.println("Try block");
String firstName=request.getParameter("firstName");
System.out.println("First name : "+firstName);
String lastName=request.getParameter("lastName");
System.out.println("Last name : "+lastName);
int age=Integer.parseInt(request.getParameter("age"));
System.out.println("Age : "+age);
PrintWriter pw=response.getWriter();
response.setContentType("text/pain");
pw.print(firstName+","+lastName+","+age);
System.out.println("Send response");
}catch(Exception e)
{
try
{
response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
}catch(Exception ee)
{
// do nothing
}
}
}
}