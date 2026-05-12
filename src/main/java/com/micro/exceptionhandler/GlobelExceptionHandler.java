package com.micro.exceptionhandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobelExceptionHandler 
{
	@ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<String>handleresourcenotfoundexception(ResourceNotFoundException ex)
  {
	return new ResponseEntity<String>(ex.getMessage(),HttpStatus.NOT_FOUND);
	  
  }
}
