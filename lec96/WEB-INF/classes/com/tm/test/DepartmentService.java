package com.tm.test;
import java.util.*;
public class DepartmentService implements java.io.Serializable
{
public void addDepartment(Department department) throws ServiceException
{
if(department==null)
{
throw new ServiceException("Code and title does not exists.");
}
int code=department.getCode();
String title=department.getTitle();
if(title.equals("Sales"))
{
throw new ServiceException("Its not title should be added.");
}
System.out.println("Title is : "+title);
System.out.println("Code : "+code);
}
public List<Department> getDepartments() throws ServiceException
{
List<Department> list;
list=new ArrayList<>();
Department department=new Department();
department.setCode(1);
department.setTitle("Manager");
department.setCode(2);
department.setTitle("Clerk");
department.setCode(3);
department.setTitle("Team Leader");
department.setCode(4);
department.setTitle("GetKeper");
try
{
list.add(department);
}catch(Exception exception)
{
throw new ServiceException("Some problem");
}
return list;
}
}