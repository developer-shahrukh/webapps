package com.tm.test.servlets;
import javax.servlet.*;
import javax.servlet.http.*;
import com.tm.test.*;
import com.google.gson.*;
import java.io.*;
public class TMService extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
System.out.println("Entry in servlet");
try
{
PrintWriter pw=response.getWriter();
response.setContentType("application/json");
response.setCharacterEncoding("utf-8");
DepartmentService department=new DepartmentService();
Object obj=department.getDepartments();
ServiceResponse serviceResponse=new ServiceResponse();
serviceResponse.setSuccess(true);
serviceResponse.setException(null);
serviceResponse.setResult(obj);
Gson gson=new Gson();
String jsonString=gson.toJson(serviceResponse);
pw.print(jsonString);
pw.flush();
}catch(Exception exception)
{
System.out.println(exception.getMessage());
System.out.println("Problem in servlet method");
}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
try
{
BufferedReader bufferReader=request.getReader();
StringBuffer stringBuffer=new StringBuffer();
String str;
while(true)
{
str=bufferReader.readLine();
if(str==null) break;
stringBuffer.append(str);
}
String rawData=stringBuffer.toString();
Gson gson=new Gson();
Department d=gson.fromJson(rawData,Department.class);
PrintWriter pw=response.getWriter();
response.setContentType("application/json");
response.setCharacterEncoding("utf-8");
Department department=new Department();
DepartmentService departmentService=new DepartmentService();
departmentService.addDepartment(department);
ServiceResponse serviceResponse=new ServiceResponse();
if(departmentService==null)
{
serviceResponse.setSuccess(false);
serviceResponse.setResult(null);
serviceResponse.setException(new RuntimeException("Some error"));
pw.print(gson.toJson(d));
pw.flush();
}
else
{
serviceResponse.setSuccess(true);
serviceResponse.setResult(null);
serviceResponse.setException(null);
pw.print(gson.toJson(d));
pw.flush();
}
}catch(Exception exception)
{
System.out.println(exception.getMessage());
}

}
}