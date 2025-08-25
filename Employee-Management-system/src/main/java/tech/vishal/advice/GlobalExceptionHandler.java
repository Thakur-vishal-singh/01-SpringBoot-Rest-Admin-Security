package tech.vishal.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import tech.vishal.response.AppResponse;

public class GlobalExceptionHandler {

	
	 @ExceptionHandler(Exception.class)
	    public ResponseEntity<AppResponse<Object>> handleGlobalException(Exception ex, WebRequest request) {
	        AppResponse<Object> response = new AppResponse<>(
	                HttpStatus.INTERNAL_SERVER_ERROR.value(),
	                ex.getMessage(),
	                null,
	                request.getDescription(false).replace("uri=", "")
	        );
	        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
//		this.status = status;
//		this.message = message;
//		this.data = data;
	
}
