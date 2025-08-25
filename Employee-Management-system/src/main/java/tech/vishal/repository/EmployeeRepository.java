package tech.vishal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import tech.vishal.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{

	
	
	
}
