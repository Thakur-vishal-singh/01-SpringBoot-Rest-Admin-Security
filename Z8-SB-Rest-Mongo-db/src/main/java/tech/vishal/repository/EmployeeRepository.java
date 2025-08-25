package tech.vishal.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import tech.vishal.entity.Employee;


public interface EmployeeRepository extends MongoRepository<Employee, String>{

	Optional<Employee> findByEmail(String email);

}
