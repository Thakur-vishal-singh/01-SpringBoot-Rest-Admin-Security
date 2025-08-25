package tech.vishal.service;

import java.util.List;

import tech.vishal.dto.EmployeeDto;

public interface EmployeeService {

	 EmployeeDto createEmployee(EmployeeDto employeeDto);
	
	 EmployeeDto getEmployeeById(Long id);
	
	 Iterable<EmployeeDto>  getAllEmployee();
	
	List<EmployeeDto> getAllEmployee2();
	
	EmployeeDto updateEmployee(Long employeeId, EmployeeDto updateEmployee);
	
	void deleteEmployee(Long employeeId);
	
	
	
}
