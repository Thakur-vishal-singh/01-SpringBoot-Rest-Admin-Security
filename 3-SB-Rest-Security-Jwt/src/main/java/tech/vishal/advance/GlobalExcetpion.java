package tech.vishal.advance;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import tech.vishal.exception.BookAlreadyExistException;
import tech.vishal.exception.BookNotFoundException;

@RestControllerAdvice
public class GlobalExcetpion {

	@ExceptionHandler(BookNotFoundException.class)
	public ResponseEntity<String> handlerBookNotFoundException(BookNotFoundException ex){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
	}
	
	@ExceptionHandler(BookAlreadyExistException.class)
	public ResponseEntity<String> handlerBookAlreadyExistExcetpion(BookAlreadyExistException ex){
	return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());	
	}
	
	
	
	
	
	
	
}
