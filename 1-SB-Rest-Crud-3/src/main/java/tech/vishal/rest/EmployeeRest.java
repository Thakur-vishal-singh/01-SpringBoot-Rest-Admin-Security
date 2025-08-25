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
import tech.vishal.service.EmployeeService;

@RestController
@RequestMapping(value="/api/employees")
public class EmployeeRest {

	@Autowired
	private EmployeeService empService;
	
	
	@GetMapping(value="/{id}")
	public ResponseEntity<Employee> getEmployee(@PathVariable Integer id){
		Employee fetchEmployeeId = empService.fetchEmployeeId(id);
		if(fetchEmployeeId==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
		return ResponseEntity.ok(fetchEmployeeId);
	}
	
	
	@GetMapping(value="/all")
	public ResponseEntity<List<Employee>> getAllEmployee(){
		List<Employee> fetchAllEmployee = empService.fetchAllEmployee();
		if(fetchAllEmployee.isEmpty()  || fetchAllEmployee == null) {
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.ok(fetchAllEmployee);
	}
	
	
	
	@PostMapping(value="register")
	public ResponseEntity<Employee> registerEmployee(@RequestBody Employee Emp){
		Employee saveEmployee = empService.saveEmployee(Emp);
		if(saveEmployee==null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
		}else {
			return ResponseEntity.status(HttpStatus.CREATED).body(saveEmployee);
		}
	}
	
	@PutMapping(value="/update")
	public ResponseEntity<Employee> updateEmployee(@RequestBody Employee empUpdate){
		Employee updateEmployee = empService.updateEmployee(empUpdate);
		if(updateEmployee==null) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}else {
			return ResponseEntity.ok(updateEmployee);
		}
	}
	
	
	@DeleteMapping(value="/delete/{id}")
	public ResponseEntity<Void> deleteEmployee(@PathVariable Integer id){
		Boolean deleteEmployeeId = empService.deleteEmployeeId(id);
		if(!deleteEmployeeId) 
			return null;
		else
		return null;
	}
	
	
	@PatchMapping(value="/update/{id}")
 	public ResponseEntity<Employee> partailUpdate(@RequestBody Map<String, Object> filterMap, @PathVariable Integer id ){
			Employee updatePartical = empService.updatePartical(id, filterMap);
			if(updatePartical==null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
			}
		return ResponseEntity.ok(updatePartical);
	}
	
	
	
	
}
