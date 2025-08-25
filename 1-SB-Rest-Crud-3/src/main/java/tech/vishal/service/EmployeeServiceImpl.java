package tech.vishal.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import tech.vishal.entity.Employee;
import tech.vishal.repository.EmployeeRepository;

@RequiredArgsConstructor
@Service
public class EmployeeServiceImpl implements EmployeeService{

	private final EmployeeRepository empRepo;

	
	@Override
	public Employee fetchEmployeeId(Integer id) {
		return empRepo.findById(id).orElse(null);
	}

	@Override
	public Employee saveEmployee(Employee emp) {
		 Boolean isEmailExit = empRepo.existsByEmail(emp.getEmail());
		 if(isEmailExit) {
			 return null;
		 }
		return empRepo.save(emp);
	}

	@Override
	public List<Employee> fetchAllEmployee() {
		return empRepo.findAll();
	}

	@Override
	public Employee updateEmployee(Employee emp) {
		Boolean existsByEmail = empRepo.existsByEmail(emp.getEmail());
		if(existsByEmail)
				return empRepo.save(emp);
		else
				return null;
	}

	@Override
	public Boolean deleteEmployeeId(Integer id) {
		if(empRepo.existsById(id)) {
			empRepo.deleteById(id);
			return true;
		}else
			return false;
	}

	@Override
	public Employee updatePartical(Integer id, Map<String, Object> filterMap) {
		Double sal = (Double)filterMap.get("sal");
		String email = (String)filterMap.get("email");
		if(empRepo.findById(id).isPresent()) {
			empRepo.partailUpdateEmp(sal, email, id);
			return empRepo.findById(id).orElseThrow(null);
		}
		return null;
	}

}
