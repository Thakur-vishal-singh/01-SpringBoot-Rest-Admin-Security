package tech.vishal.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;
import tech.vishal.entity.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	
	
	Boolean existsByEmail(String id);
	
	@Modifying
	@Transactional
	@Query(value="update emp_rest1 set sal=?1, email=?2 where emp_id=?3", nativeQuery = true)
	Integer partailUpdateEmp(Double sal,String email, Integer id);
	
}
