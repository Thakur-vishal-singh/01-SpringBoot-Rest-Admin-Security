package tech.vishal.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;
import tech.vishal.dto.EmployeeDto;
import tech.vishal.service.EmployeeService;

@AllArgsConstructor
@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

	private EmployeeService employeeService;
	
	// build add Employee REST API
	
	@PostMapping
	public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto){
		EmployeeDto saveEmp = employeeService.createEmployee(employeeDto);
		return new ResponseEntity<>(saveEmp, HttpStatus.CREATED);
	}
	
	@GetMapping("{id}")  
	public ResponseEntity<EmployeeDto> findByEmployee(@PathVariable Long id){
		EmployeeDto empId =  employeeService.getEmployeeById(id);
		return ResponseEntity.ok(empId);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<EmployeeDto>> getAllEmployee(){
		List<EmployeeDto> allEmployee2 = employeeService.getAllEmployee2();
		return new ResponseEntity<List<EmployeeDto>>(allEmployee2, HttpStatus.OK);
	}
	
	@PutMapping(value="{id}")
	public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable("id") Long empoyeeId,
																							@RequestBody EmployeeDto updateEmployee)
	{
		EmployeeDto updateEmployee2 = employeeService.updateEmployee(empoyeeId, updateEmployee);
		return ResponseEntity.ok(updateEmployee2); // this is the short cut for this return new ResponseEntity<List<EmployeeDto>>(updateEmployee2, HttpStatus.OK);
	}
	
	
	
	
	
	
	
}
