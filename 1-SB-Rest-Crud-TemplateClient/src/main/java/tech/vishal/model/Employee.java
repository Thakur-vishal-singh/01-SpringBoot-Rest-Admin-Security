package tech.vishal.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Employee {

	private Integer empId;
	private String eName;
	private String email;
	private Double sal;
	
}

