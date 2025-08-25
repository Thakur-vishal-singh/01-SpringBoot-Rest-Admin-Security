package tech.vishal.service;

import java.util.List;
import java.util.Map;

import tech.vishal.entity.Employee;

public interface EmployeeService {
	
	   Employee fetchEmployeeId(Integer id);
	
	   Employee saveEmployee(Employee emp);
	   
	   List<Employee> fetchAllEmployee();
	   
	   Employee updateEmployee(Employee emp);
	   
	   Boolean deleteEmployeeId(Integer id);
	   
	   Employee updatePartical(Integer id,Map<String , Object> filterMap);
	   
	   
}
