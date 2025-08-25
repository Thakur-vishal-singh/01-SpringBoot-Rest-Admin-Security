package tech.vishal.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import tech.vishal.exception.EmployeeAlreadyExistException;
import tech.vishal.exception.EmployeeNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<String> handleEmployeeNotFoundException(EmployeeNotFoundException ex){
		return new ResponseEntity<String>("Error :"+ex.getMessage(),HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(EmployeeAlreadyExistException.class)
	public ResponseEntity<String> handlerEmployeeAlreadyExistsException(EmployeeAlreadyExistException ex){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error :"+ex.getMessage());
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handleException(Exception ex){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error :"+ex.getMessage());
	}
	
	
}
