package tech.vishal.response;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppResponse<T> {

	private Integer status;
	private String message;
	private LocalDateTime timestamp = LocalDateTime.now(); // default value
	private String path;
	private T data;

	// Optional: You can create a custom constructor if needed
	public AppResponse(Integer status, String message, T data, String path) {
		this.status = status;
		this.message = message;
		this.data = data;
		this.path = path;
		this.timestamp = LocalDateTime.now();
	}
}
