package com.tm.test;
public class ServiceException extends Exception
{
public String message;
public ServiceException(String message)
{
super(message);
}
}