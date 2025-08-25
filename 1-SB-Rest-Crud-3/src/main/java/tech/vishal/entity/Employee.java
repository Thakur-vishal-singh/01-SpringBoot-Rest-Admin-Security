package tech.vishal.entity;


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
public class Employee {

	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY)
	private Integer empId;
	
	@Column(nullable = false)
	private String eName;
	
	@Column(nullable = false, unique=true)
	private String email;
	
	private Double sal;
	
	
	
}
