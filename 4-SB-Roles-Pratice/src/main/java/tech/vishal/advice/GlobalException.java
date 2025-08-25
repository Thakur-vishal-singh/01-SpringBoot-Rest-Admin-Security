package tech.vishal.advice;

import java.nio.file.AccessDeniedException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import tech.vishal.exception.InvalidTokenException;
import tech.vishal.exception.TokenExpiredException;
import tech.vishal.exception.UserAlreadyExistException;
import tech.vishal.exception.UserNotFoundException;
import tech.vishal.response.AppResponse;

@RestControllerAdvice
public class GlobalException {
	
	
	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<AppResponse> handleAccessDeniedException(AccessDeniedException ex) {
		AppResponse buidlResponse = AppResponse.buidlResponse(ex.getMessage(),HttpStatus.BAD_REQUEST);
		return ResponseEntity.badRequest().body(buidlResponse);
	}
	
	@ExceptionHandler(UserAlreadyExistException.class)
	public ResponseEntity<AppResponse> handleUserAlreadyExistException(UserAlreadyExistException ex) {
		AppResponse buidlResponse = AppResponse.buidlResponse(ex.getMessage(),HttpStatus.BAD_REQUEST);
		return ResponseEntity.badRequest().body(buidlResponse);
	}
	
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<AppResponse> handleUserNotFoundException(UserNotFoundException ex) {
		AppResponse buidlResponse = AppResponse.buidlResponse(ex.getMessage(),HttpStatus.BAD_REQUEST);
		return ResponseEntity.badRequest().body(buidlResponse);
	}
	
	 @ExceptionHandler(TokenExpiredException.class)
	    public ResponseEntity<AppResponse> handleTokenExpired(TokenExpiredException ex) {
			AppResponse buidlResponse = AppResponse.buidlResponse(ex.getMessage(),HttpStatus.UNAUTHORIZED);
			return ResponseEntity.badRequest().body(buidlResponse);
	    }

	    @ExceptionHandler(InvalidTokenException.class)
	    public ResponseEntity<AppResponse> handleInvalidToken(InvalidTokenException ex) {
	    	AppResponse buidlResponse = AppResponse.buidlResponse(ex.getMessage(),HttpStatus.UNAUTHORIZED);
			return ResponseEntity.badRequest().body(buidlResponse);
	    }
	
	
	
	
	
	
	
}
