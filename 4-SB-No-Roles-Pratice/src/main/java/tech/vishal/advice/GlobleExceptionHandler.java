package tech.vishal.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import tech.vishal.exception.UserAlreadyExitException;
import tech.vishal.exception.UserNotFoundException;
import tech.vishal.response.AppResponse;
import tech.vishal.util.AppResponseUtil;

@RestControllerAdvice
public class GlobleExceptionHandler {
	
//	@ExceptionHandler(UserAlreadyExitException.class)
//	public ResponseEntity<AppResponse> HandlerUserAlreadyExitException(UserAlreadyExitException ex){
//		AppResponse appResponse = new AppResponse();
//		appResponse.setMessage(ex.getMessage());
//		appResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
//		return ResponseEntity.ok(appResponse);	
//	}								|| this is better program both same
	
	
	@ExceptionHandler(UserAlreadyExitException.class)
	public ResponseEntity<AppResponse> handlerUserAlreadyExitException(UserAlreadyExitException ex) {
	    HttpStatus status = HttpStatus.BAD_REQUEST;
	    AppResponse response = AppResponseUtil.buildResponse(ex.getMessage(), status);
	    return ResponseEntity.status(status).body(response);
	}


	
	
//	@ExceptionHandler(UserNotFoundException.class)
//	public ResponseEntity<AppResponse> HandlerUserNotFoundException(UserNotFoundException ex){
//		AppResponse appResponse = new AppResponse();
//		appResponse.setMessage(ex.getMessage());
//		appResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
//		return ResponseEntity.ok(appResponse);	
//	}							|| this is better program both same
	
	
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<AppResponse> HandlerUserNotFoundException(UserNotFoundException ex){
		 HttpStatus status = HttpStatus.BAD_REQUEST;
		    AppResponse response = AppResponseUtil.buildResponse(ex.getMessage(), status);
		    return ResponseEntity.status(status).body(response);
	}
	
}
