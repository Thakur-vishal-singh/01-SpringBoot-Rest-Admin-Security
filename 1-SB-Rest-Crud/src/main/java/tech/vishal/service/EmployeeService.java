package tech.vishal.service;

import java.util.List;

import tech.vishal.dto.EmployeeDto;
import tech.vishal.entity.Employee;

public interface EmployeeService {

	EmployeeDto fetchEmployee(Integer id);
	
	List<EmployeeDto> fetchAllEmployee();
	
	List<EmployeeDto> saveAllEmployee(List<EmployeeDto> empDto); 
	
	EmployeeDto saveEmployee(EmployeeDto dto);
	
	Boolean emailUnique(String email);
	
	
}
