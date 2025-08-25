package tech.vishal.restcont;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import tech.vishal.dto.EmployeeDto;
import tech.vishal.excetpion.EmployeeAlreadyExistException;
import tech.vishal.excetpion.EmployeeNotFoundException;
import tech.vishal.response.AppResponse;
import tech.vishal.service.EmployeeServiceImpl;

@Tag(name = "Employees", description = "Employee Rest API ")
@RestController // this annotation is combine of the @Controller + @ResponseBody { Json data
				// response give }
@RequestMapping(value = "/api/employees")
@CrossOrigin
public class EmployeeRest {

	@Autowired
	EmployeeServiceImpl employeeService;

	@Operation(summary = "Get employee by ID", description = "Fetch a specific employee using their unique ID")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Employee found"),
			@ApiResponse(responseCode = "404", description = "Employee not found") })
	@GetMapping(value = "/{id}")
	public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Integer id) {
		// call service.fectchEmployeeById(id)
		EmployeeDto fetchEmployee = employeeService.fetchEmployee(id);
		if (Objects.nonNull(fetchEmployee)) {
			return new ResponseEntity<EmployeeDto>(fetchEmployee, HttpStatus.OK);
		}
		throw new EmployeeNotFoundException("employee not found exception "+id);
	}

	
	
	@Operation(summary = "Get all employees", description = "Fetch a list of all employees")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Employees retrieved"),
			@ApiResponse(responseCode = "204", description = "No employees found") })
	@GetMapping("/all")
	public ResponseEntity<List<EmployeeDto>> getAllEmployee() {
		List<EmployeeDto> fetchAllEmployee = employeeService.fetchAllEmployee();

		if (fetchAllEmployee == null || fetchAllEmployee.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		} else {
			return new ResponseEntity<>(fetchAllEmployee, HttpStatus.OK);
		}
	}

	
	
	@Operation(summary = "Register new employee", description = "Register an employee if email is unique")
	@ApiResponses(value = { @ApiResponse(responseCode = "201", description = "Employee registered"),
			@ApiResponse(responseCode = "409", description = "Duplicate email"),
			@ApiResponse(responseCode = "500", description = "Registration failed") })
	@PostMapping("/register")
	public ResponseEntity<AppResponse<String>> registerEmployee(@RequestBody EmployeeDto emp) {
		Boolean emailUnique = employeeService.emailUnique(emp.getEmail());
		AppResponse<String> response = new AppResponse<>();

		if (emailUnique==true) {
		throw new EmployeeAlreadyExistException("Employee alreday exits ");
		}
		EmployeeDto saveEmployee = employeeService.saveEmployee(emp);
		if (saveEmployee != null) {
			response.setStatus(HttpStatus.CREATED.value()); // 201 Created
			response.setMessage("Success");
			response.setData("registation is success");
			return new ResponseEntity<>(response, HttpStatus.CREATED);
		} 
		else {
			response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());// 500 Internal Server Error
			response.setMessage("Failed");
			response.setData("registation failed");
			return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	
	
	@Operation(summary = "Save multiple employees", description = "Bulk register employees")
	@ApiResponses(value = { @ApiResponse(responseCode = "201", description = "Employees registered"),
			@ApiResponse(responseCode = "400", description = "Invalid input data") })
	@PostMapping("/saveAll")
	public ResponseEntity<List<EmployeeDto>> saveAllEmployee(@RequestBody List<EmployeeDto> employeeDto) {
		List<EmployeeDto> savedEmployee = employeeService.saveAllEmployee(employeeDto);
		if (savedEmployee != null) {
			return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee); // 201 Created
		}
		return ResponseEntity.badRequest().build(); // 400 Bad Request
	}
}
