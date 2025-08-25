package tech.vishal.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import tech.vishal.excetpion.EmployeeAlreadyExistException;
import tech.vishal.excetpion.EmployeeNotFoundException;
import tech.vishal.response.AppResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EmployeeAlreadyExistException.class)
	public ResponseEntity<AppResponse<String>> handlerEmployeeAlreadyExistException(EmployeeAlreadyExistException ex){
		AppResponse<String> response = new AppResponse<>();
		response.setStatus(HttpStatus.CONFLICT.value());
		response.setMessage(ex.getMessage());
		response.setData(null);
		return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}
	
	
	
	
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<AppResponse<String>> handlerEmployeeNotFoundException(EmployeeNotFoundException ex){
		AppResponse<String> response = new AppResponse<>();
		response.setStatus(HttpStatus.NOT_FOUND.value());
		response.setData(ex.getMessage());
		response.setMessage("No Data");
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	} 
	
	
	
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<AppResponse<String>> handlerException(Exception ex){
		AppResponse<String> response = new AppResponse<>();
		response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
		response.setData(ex.getMessage());
		response.setMessage("Failed");
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
	}
	
}
