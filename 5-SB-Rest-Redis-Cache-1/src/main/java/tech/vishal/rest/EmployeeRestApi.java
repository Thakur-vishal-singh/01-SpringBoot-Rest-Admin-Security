package tech.vishal.rest;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tech.vishal.entity.Employee;
import tech.vishal.exception.EmployeeAlreadyExistException;
import tech.vishal.exception.EmployeeNotFoundException;
import tech.vishal.service.EmployeeServiceImpl;

@RestController
@RequestMapping(value="/api/employees")
public class EmployeeRestApi {

	@Autowired
	EmployeeServiceImpl employeeService;
	
	@GetMapping(value="{id}", 
			produces={"application/json"})
	public ResponseEntity<Employee> getEmployee(@PathVariable Integer id){
		Employee fetchEmployee = employeeService.fetchEmployee(id);
		if(fetchEmployee==null) 
			throw new EmployeeNotFoundException("Employee id with "+id+" does not exits!");
		else 
			return new ResponseEntity<Employee>(fetchEmployee, HttpStatus.OK); // 200 ok 
	}
	
	
	@GetMapping(value="/all", produces={"application/json"})
	public ResponseEntity<List<Employee>> getAllEmployee(){
		List<Employee> fetchAllEmployee = employeeService.fetchAllEmployee();
		if(fetchAllEmployee ==null || fetchAllEmployee.isEmpty() ) 
			return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204 No Content 
		else
			return new ResponseEntity<List<Employee>>(fetchAllEmployee, HttpStatus.OK); // 200 OK 
	}
	
	
@PostMapping(value = "/register",
									consumes = {"application/json"})
	public ResponseEntity<Employee> saveEmployee(@RequestBody Employee emp){	
		Employee saveEmployee = employeeService.saveEmployee(emp);  // in the server method we will give null if we found the email
		if(saveEmployee == null)
			throw new EmployeeAlreadyExistException("Employee With id +"+emp.getEmail()+" already exists");
		else
			return new ResponseEntity<Employee>(saveEmployee, HttpStatus.CREATED); // 201 created 
}
	
	@PutMapping(value ="/update", 
							consumes="application/xml")
	public ResponseEntity<Employee> updateEmployee(@RequestBody Employee emp){
		
		Employee updateEmployee = employeeService.updateEmployee(emp);
		if(updateEmployee==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // TODO 404 Not Found
		}
		return ResponseEntity.ok(updateEmployee); // TODO 200 OK with updated entity
	}
	
	
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable Integer id){
		Boolean removeEmployee = employeeService.removeEmployee(id);
		if(!removeEmployee) 
			return ResponseEntity.status(HttpStatus.NOT_FOUND)
											 .body("Employee is not Found");
		else 
		return ResponseEntity.ok("Employee is Deleted ............");
	}
	
	
	@PatchMapping(value ="/update/{id}", 
							consumes="application/xml"
							 )
	public ResponseEntity<Employee> partialUpdate(@RequestBody Map<String, Object> fieldsMap, @PathVariable Integer id){
	
		Employee updateEmployeeById = employeeService.updateEmployeeById(id, fieldsMap);
		
		if(updateEmployeeById==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(updateEmployeeById);
	}
	
	
	
}
