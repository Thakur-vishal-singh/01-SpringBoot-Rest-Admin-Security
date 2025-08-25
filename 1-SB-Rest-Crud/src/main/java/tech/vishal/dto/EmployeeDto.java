package tech.vishal.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {
	
	private String ename;
	
	private String email;
	
	private String number;
	
	private Double sal;
	
	private String pwd;
	
	private String oldPwd;
	
	
}
