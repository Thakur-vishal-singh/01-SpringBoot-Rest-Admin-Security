package tech.vishal.dto;

import java.util.List;

import lombok.Data;

@Data
public class RegisterRequest {

	 	private String name;
	    private String number;
	    private String email;
	    private String password;
	    private List<String> roles;
	
}
