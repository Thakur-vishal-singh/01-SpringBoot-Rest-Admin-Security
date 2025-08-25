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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import tech.vishal.entity.Employee;
import tech.vishal.exception.EmployeeAlreadyExistException;
import tech.vishal.exception.EmployeeNotFoundException;
import tech.vishal.service.EmployeeServiceImpl;

@RestController
@RequestMapping(value="/api/employees")
@Tag(name = "Employee", description="EmployeeRestApi")
public class EmployeeRestApi {

	@Autowired
	EmployeeServiceImpl employeeService;
	
	@Operation(summary = "get employee by id", description = "Fetches emlpyee by id ")
	@ApiResponse(responseCode = "200", description = "Employee retrived from db succesfully")
	@GetMapping(value="{id}", 
			produces={"application/xml", "application/json"})
	public ResponseEntity<Employee> getEmployee(@Parameter(description = "empno to fetch the details") @PathVariable Integer id){
		Employee fetchEmployee = employeeService.fetchEmployee(id);
		if(fetchEmployee==null) 
			throw new EmployeeNotFoundException("Employee id with "+id+" does not exits!");
		else 
			return new ResponseEntity<Employee>(fetchEmployee, HttpStatus.OK); // 200 ok 
	}
	
	
	@Operation(summary = "get all employee", description = "fetch all list of employee data",
			responses  = {
					@ApiResponse(responseCode = "200", description = "get all data"),
					@ApiResponse(responseCode = "404", description = "Empty employe data")
			})
	@GetMapping(value="/all", produces={"application/xml", "application/json"})
	public ResponseEntity<List<Employee>> getAllEmployee(){
		List<Employee> fetchAllEmployee = employeeService.fetchAllEmployee();
		if(fetchAllEmployee ==null || fetchAllEmployee.isEmpty() ) 
			return new ResponseEntity<>(HttpStatus.NO_CONTENT); // 204 No Content 
		else
			return new ResponseEntity<List<Employee>>(fetchAllEmployee, HttpStatus.OK); // 200 OK 
	}
	
	
//	@PostMapping(value = "/register",  // this we did comment for test easy we can keep this also instant of lower data
//			consumes = {"application/xml", "application/json"}, produces={"application/xml","application/json"}) 		for both xml and json send the data 
	@Operation(summary = "save Employee", description = "it save the unicque employee data in the db")
	@ApiResponses(value = {
			@ApiResponse(responseCode ="200", description = "Save the employee data success"),
			@ApiResponse(responseCode = "404", description = "data not saved ")
	})
	@PostMapping(value = "/register",
									consumes = {"application/json"}, produces={"application/xml"})
	public ResponseEntity<Employee> saveEmployee(@io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Employee to be added") @RequestBody Employee emp){	
		Employee saveEmployee = employeeService.saveEmployee(emp);  // in the server method we will give null if we found the email
		if(saveEmployee == null)
			throw new EmployeeAlreadyExistException("Employee With id +"+emp.getEmail()+" already exists");
		else
			return new ResponseEntity<Employee>(saveEmployee, HttpStatus.CREATED); // 201 created 
}
	
	@Operation(summary = "update employee", description = "Employee full details update if the employee email is exit then only")
			@ApiResponses(
					value= {
							@ApiResponse(responseCode = "200", description = "employee update success"),
							@ApiResponse(responseCode = "404", description="employe update failed")
					})					
	@PutMapping(value ="/update", 
							consumes="application/xml", produces="application/xml")
	public ResponseEntity<Employee> updateEmployee(@RequestBody Employee emp){
		
		Employee updateEmployee = employeeService.updateEmployee(emp);
		if(updateEmployee==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // TODO 404 Not Found
		}
		return ResponseEntity.ok(updateEmployee); // TODO 200 OK with updated entity
	}
	
	
	
	@Operation(summary="Delete Employee", description="delete employee based on the employee id")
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
							consumes="application/xml", 
							produces="application/xml" )
	public ResponseEntity<Employee> partialUpdate(@Parameter @RequestBody Map<String, Object> fieldsMap, @PathVariable Integer id){
	
		Employee updateEmployeeById = employeeService.updateEmployeeById(id, fieldsMap);
		
		if(updateEmployeeById==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(updateEmployeeById);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
}
