package tech.vishal.util;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.Builder;
import tech.vishal.response.AppResponse;

@Builder
public class AppResponseUtil {

	
	 public static AppResponse buildResponse(String message, HttpStatus status) {
	        AppResponse response = new AppResponse();
	        response.setMessage(message);
	        response.setStatusCode(status.value());
	        response.setDateTime(LocalDateTime.now());
	        return response;
	    }
}
