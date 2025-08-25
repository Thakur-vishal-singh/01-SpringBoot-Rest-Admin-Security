package tech.vishal.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import tech.vishal.exception.ProductNotFoundException;

@RestControllerAdvice
public class GlobalExceptionAdvice {

	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<String> handlerProductNotFoundException(
			ProductNotFoundException productNotFoundException){
	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(productNotFoundException.getMessage());	
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handlerException(Exception ex){
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}
	
	
}
