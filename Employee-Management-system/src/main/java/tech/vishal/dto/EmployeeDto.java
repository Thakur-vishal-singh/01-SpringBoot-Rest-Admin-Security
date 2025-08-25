package tech.vishal.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {

	private Long Id;
	
	@NotBlank(message = "First name cannot be null")
	private String firstName;
	
	@NotBlank(message = "Last name cannot be null")
	private String lastName;
	
	
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email")
	private String email;
	
	
}
