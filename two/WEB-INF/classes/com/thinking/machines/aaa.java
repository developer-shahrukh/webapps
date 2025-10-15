package com.thinking.machines;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
public class aaa extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
try
{
String name=request.getParameter("name");
System.out.println("Data Arrived");
System.out.println("Name : "+name);
PrintWriter pw=response.getWriter();
response.setContentType("text/html");
pw.println("<!DOCTYPE HTML>");
pw.println("<html lan='en'>");
pw.println("<head>");
pw.println("<meta charset='utf-8'>");
pw.println("<title>Second Application</title>");
pw.println("<script>");
pw.println("function validateForm(frm)");
pw.println("{");
pw.println("var nn=frm.city.value.trim();");
pw.println("if(cc.length==0)");
pw.println("{");
pw.println("alert('City required');");
pw.println("frm.city.focus();");
pw.println("return false;");
pw.println("}");
pw.println("return true;");
pw.println("}");
pw.println("</script>");
pw.println("</head>");
pw.println("<body>");
pw.println("<form action='/two/bbb' onsubmit='return validateForm(this)'>");
pw.println("<input type='text' name='name' id='name'>");
pw.println("<input type='text' name='name' id='name' value='Rajesh'>");
pw.println("<input type='text' name='name' id='name' value='"+name+"'>");
pw.println("<input type='hidden' name='name' id='name' value='"+name+"'>");
pw.println("City;");
pw.println("<input type='text' name='city' id='city'>");
pw.println("<br>");
pw.println("<button type='submit'>Save</button>");
pw.println("</form>");
pw.println("</body>");
pw.println("</html>");
}catch(Exception e)
{
System.out.println(e); // remove after testing
}
}
}