package tech.vishal.response;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class AppResponse {

	
	String messgae;
	
	Integer statusCode;

	LocalDateTime dateTime;
	
	
	public static AppResponse buidlResponse(String message, HttpStatus StatusCode) {
		
		AppResponse appResponse = new AppResponse();
		appResponse.setMessgae(message);
		appResponse.setStatusCode(StatusCode.value());
		appResponse.setDateTime(LocalDateTime.now());
		
		return appResponse;
	}
	
	
}
