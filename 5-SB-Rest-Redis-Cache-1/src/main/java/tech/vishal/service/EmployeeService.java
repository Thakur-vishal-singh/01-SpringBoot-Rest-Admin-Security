package tech.vishal.service;

import java.util.List;
import java.util.Map;


import tech.vishal.entity.Employee;

public interface EmployeeService {

	Employee fetchEmployee(Integer id);
	
	List<Employee> fetchAllEmployee();

	Employee saveEmployee(Employee emp);

	Employee updateEmployee(Employee empUpdate);

	Boolean removeEmployee(Integer id);
	
	Employee updateEmployeeById(Integer id, Map<String, Object> fieldsMap);
	
	
}
