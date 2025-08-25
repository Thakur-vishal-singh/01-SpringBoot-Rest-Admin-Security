package tech.vishal.entity;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="empRest1")
@Schema(description = "Employee fields")
public class Employee {

	@Schema(description = "id of the employee", example="1")
	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY)
	private Integer empId;
	
	
	@Schema(description = "employee name", example="xyz")
	@Column(nullable = false)
	private String eName;
	
	@Schema(description = "email", example="xyz@gmail.com")
	@Column(nullable = false, unique=true)
	private String email;
	
	@Schema(description = "sal", example="1000.00")
	private Double sal;
	
	
	
}
