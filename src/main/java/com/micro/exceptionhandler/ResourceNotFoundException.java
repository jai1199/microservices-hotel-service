package com.micro.exceptionhandler;

public class ResourceNotFoundException extends RuntimeException
{
  public ResourceNotFoundException()
  {
	  super("server not found exception");
  }
  public ResourceNotFoundException(String message)
  {
	  super(message);
  }
}
