package tech.vishal.service;


import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tech.vishal.entity.Employee;
import tech.vishal.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	@Autowired
	EmployeeRepository employeeRepository;
	
	@Override
	public List<Employee> fetchAllEmployee() {
		return employeeRepository.findAll(); // this is better then blow don't use the blow i think sir also dinn't use this  
	}	//return employeeRepository.findAll().stream().collect(Collectors.toList());  both are same but above is direct and better one 
	
	
	@Override
	public Employee fetchEmployee(Integer id) {
		return employeeRepository.findById(id)
												.orElse(null); // or throw a custom exception 
	}
	
	
	
	@Override
	public Employee saveEmployee(Employee emp) {
		Boolean existsByEmail = employeeRepository.existsByEmail(emp.getEmail());
		if(existsByEmail) {
			return null;
		}
		return employeeRepository.save(emp);
	}
	
	
	
	@Override
	public Employee updateEmployee(Employee empUpdate) {		
		employeeRepository.findById(empUpdate.getEmpId()).orElse(null);
		if(employeeRepository.existsByEmail(empUpdate.getEmail())) {
			return null;
		}
		return employeeRepository.save(empUpdate);
	}
	
	
	
	@Override
	public Boolean removeEmployee(Integer id) {
		if(employeeRepository.existsById(id)) {
			employeeRepository.deleteById(id);
			return true;
		}else 
			return false;
}
	
	
	@Override
	public Employee updateEmployeeById(Integer id, Map<String, Object> fieldsMap) {
		
		if(employeeRepository.existsById(id)) {
			Double sal = (Double)fieldsMap.get("sal");// we will the value based on the key and that we convert the object into the field what we want to set it  
			String email = (String)fieldsMap.get("email");
		employeeRepository.partialUpdateEmp(sal, email, id);
		return employeeRepository.findById(id).orElse(null);
	}
		return null;
}
	
	
	
}