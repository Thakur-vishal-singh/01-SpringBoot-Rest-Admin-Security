package tech.vishal.response;

import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AppResponse{

	String message;
	
	Integer statusCode;
	
	LocalDateTime dateTime;
	
	
}
