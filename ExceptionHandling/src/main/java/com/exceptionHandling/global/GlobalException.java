package com.exceptionHandling.global;

import java.time.LocalDate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.exceptionHandling.customexception.EmpNotFoundException;
import com.exceptionHandling.entity.ErrorMessage;

@RestControllerAdvice
public class GlobalException {
	
	@ExceptionHandler
	public ResponseEntity<?> exceptionDemo(EmpNotFoundException e){
		
		ErrorMessage em=new ErrorMessage(LocalDate.now(), e.getMessage(), " Emp not found with Id :");
		
		return new ResponseEntity<ErrorMessage>(em,HttpStatus.NOT_FOUND);
	}

}
