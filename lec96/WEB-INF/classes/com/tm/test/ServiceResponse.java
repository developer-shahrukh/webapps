package com.tm.test;
public class ServiceResponse implements java.io.Serializable
{
public Object result;
public Object exception;
public boolean isSuccess;
public ServiceResponse()
{
this.result=null;
this.exception=null;
this.isSuccess=false;
}
public void setResult(Object result)
{
this.result=result;
}
public Object getResult()
{
return this.result;
}
public void setException(Object exception)
{
this.exception=exception;
}
public Object getException()
{
return this.exception;
}
public void setSuccess(boolean isSuccess)
{
this.isSuccess=isSuccess;
}
public boolean getSuccess()
{
return this.isSuccess;
}
}