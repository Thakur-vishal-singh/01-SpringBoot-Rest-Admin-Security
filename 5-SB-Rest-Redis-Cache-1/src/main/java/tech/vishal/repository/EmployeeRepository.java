package tech.vishal.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import jakarta.transaction.Transactional;
import tech.vishal.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	
	Boolean existsByEmail(String email);
	
	@Modifying
	@Transactional
	@Query(value="update emp_rest1 set sal=?1,email=?2 where emp_id=?3", nativeQuery=true)
	Integer partialUpdateEmp(Double sal, String email,Integer id);
//	@Query(value="update  Employeee e set e.sal=?1, e.email=?2 where e.empId=?3")

	
}
