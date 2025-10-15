package com.thinking.machines.webrock.pojo;
import java.lang.reflect.*;
public class Service implements java.io.Serializable
{
private Class serviceClass;
private String path;
private Method service;
private String forwardTo;
public void setClass(Class serviceClass)
{
this.serviceClass=serviceClass;
}
public void setPath(String path)
{
this.path=path;
}
public String getPath()
{
return this.path;
}
public void setMethod(Method service)
{
this.service=service;
}
public Method getMethod()
{
return this.service;
}
public void setForwardTo(String forwardTo)
{
this.forwardTo=forwardTo;
}
public String getForwardTo()
{
return this.forwardTo;
}
}