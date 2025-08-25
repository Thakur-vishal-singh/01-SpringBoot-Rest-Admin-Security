package tech.vishal.response;

import java.time.LocalDateTime;

public class AppResponse<T> {

	private Integer status;
	
	private String message;
	
	
	private LocalDateTime timestamp;

	public LocalDateTime getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
	
    public AppResponse() {
        this.timestamp = LocalDateTime.now(); // Auto-set timestamp
    }

	
	
	// here now t become the return type not like data type 
	private T data;
	
	public T getData() {
		return data;
	}
	
	public void setData(T data) {
		this.data=data;
	}
	
	
	public void setMessage(String message) {
		this.message=message;
	}
	
	public String getMessage() {
		return message;
	}
	
	public void setStatus(Integer status) {
		this.status=status;
	}
	
	public Integer getStatus() {
		return status;
	}

	public AppResponse(Integer status, String message, T data) {
		super();
		this.status = status;
		this.message = message;
		this.data = data;
	}
	
	
	
	
	
	
}
