package com.thinking.machines.hr.servlets;
import com.thinking.machines.hr.beans.*;
import com.thinking.machines.hr.dl.*;
import javax.servlet.*;
import javax.servlet.http.*;
public class DeleteDesignation extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
RequestDispatcher requestDispatcher;
try
{
requestDispatcher=request.getRequestDispatcher("/Designations.jsp");
requestDispatcher.forward(request,response);
}catch(Exception e)
{
// do nothing
}
}
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
System.out.println("Delete Designation servlets");
try
{
RequestDispatcher requestDispatcher;
DesignationBean designationBean=(DesignationBean)request.getAttribute("designationBean");
if(designationBean==null) 
{
System.out.println("Designation Bean NULL ");
requestDispatcher=request.getRequestDispatcher("/Designations.jsp");
requestDispatcher.forward(request,response);
return;
}
int code=designationBean.getCode();
DesignationDAO designationDAO=new DesignationDAO();
System.out.println("Designation DAO Object created");
try
{
System.out.println("Before Delete method called");
designationDAO.deleteByCode(code);
System.out.println("After Delete Method called");
requestDispatcher=request.getRequestDispatcher("/Designations.jsp");
System.out.println("Designations jsp called");
requestDispatcher.forward(request,response);
System.out.println("After request forward to Designationjsp");
return;
}catch(DAOException daoException)
{
requestDispatcher=request.getRequestDispatcher("/Designations.jsp");
requestDispatcher.forward(request,response);
}
}catch(Exception exception)
{
RequestDispatcher requestDispatcher;
requestDispatcher=request.getRequestDispatcher("/ErrorPage.jsp");
try
{
requestDispatcher.forward(request,response);
}catch(Exception e)
{
// do nothing
}
}
}
}