package tech.vishal.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import tech.vishal.dto.EmployeeDto;
import tech.vishal.entity.Employee;
import tech.vishal.exception.ResourceNotFoundException;
import tech.vishal.mapper.EmployeeMapper;
import tech.vishal.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Override  // Create employee method
	public EmployeeDto createEmployee(EmployeeDto employeeDto) { // EmployeeDto is a data transfer object
		// Convert EmployeeDto to Employee entity
		Employee mapToEmployee = EmployeeMapper.mapToEmployee(employeeDto);
		// save employee to the database
		Employee saveEmp = employeeRepository.save(mapToEmployee);
		// saved employee return to the client 
		return EmployeeMapper.mapToEmployeeDto(saveEmp);
	}
	
	
	@Override
	public EmployeeDto getEmployeeById(Long id) {
		 Employee employeeId = employeeRepository.findById(id)
		 .orElseThrow(
				 ()-> new ResourceNotFoundException("Employee is not exixts with givin id"+id));
		return EmployeeMapper.mapToEmployeeDto(employeeId);
	}
	
	
	@Override
	public Iterable<EmployeeDto> getAllEmployee() {
		 Iterable<Employee> allEmployee = employeeRepository.findAll();
		 return StreamSupport.stream(allEmployee.spliterator(), false)
				 .map(EmployeeMapper::mapToEmployeeDto).toList();
	}
	
//	 we can use this method also just to show the different way to get all employee commonly we use list  not the iterable 
	@Override	
	public List<EmployeeDto> getAllEmployee2() {
		 List<Employee> allEmployee = employeeRepository.findAll();
		return allEmployee.stream()
				.map(EmployeeMapper::mapToEmployeeDto).toList();
//				.collect(Collectors.toList());
	}
	
	@Override
	public EmployeeDto updateEmployee(Long employeeId, EmployeeDto updateEmployee) {
//		Optional<Employee> byId = employeeRepository.findById(employeeId).orElseThrow(  // this is not possible when we write some other method also of optional that will return the type of class which we returning  
		Employee employee = employeeRepository.findById(employeeId).orElseThrow(
				() -> new ResourceNotFoundException("Employee is not exists with given id:"+employeeId));
		employee.setFirstName(updateEmployee.getFirstName());
		employee.setLastName(updateEmployee.getLastName());
		employee.setEmail(updateEmployee.getEmail());
		Employee saveUpdate = employeeRepository.save(employee);
		return EmployeeMapper.mapToEmployeeDto(saveUpdate);
	}
	
	
	@Override
	public void deleteEmployee(Long employeeId) {
		
		
	}
	
}
