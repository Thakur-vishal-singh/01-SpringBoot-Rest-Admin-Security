package tech.vishal.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Builder
@NoArgsConstructor
@Data
public class Employee {

	private Integer empId;
	private String eName;
	private String email;
	private Double sal;
	
	
}
