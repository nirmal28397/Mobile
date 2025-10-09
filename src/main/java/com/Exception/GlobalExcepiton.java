package com.Exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExcepiton {


	

	@ExceptionHandler (NameNotFoundException.class) 
		public ResponseEntity<Object>getmui(NameNotFoundException e) {
			return new ResponseEntity<Object>(e.getMessage(),HttpStatus.NOT_FOUND);
	}
	@ExceptionHandler (IdNotFoundException.class)
	public ResponseEntity<Object>getmui1(IdNotFoundException a) {
		  return new ResponseEntity<Object>(a.getMessage(),HttpStatus.NOT_FOUND); 
	}
	@ExceptionHandler (AgeNotFoundException.class) 
	public ResponseEntity<Object>getm(AgeNotFoundException a) {
		 return new ResponseEntity<Object>(a.getMessage(),HttpStatus.NOT_FOUND);
	}
}
