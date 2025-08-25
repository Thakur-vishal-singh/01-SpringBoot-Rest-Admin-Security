package tech.vishal.service;


import java.security.SecureRandom;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import tech.vishal.dto.EmployeeDto;
import tech.vishal.entity.Employee;
import tech.vishal.mapper.EmployeeMapper;
import tech.vishal.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	@Autowired
	EmployeeRepository employeeRepository;
	
	private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyz"; // letters only lowercase
    private static final SecureRandom random = new SecureRandom();
	
	
	@Override
	public List<EmployeeDto> fetchAllEmployee() {
		return employeeRepository.findAll()
										.stream()
										.map(EmployeeMapper::convertToDto)
										.collect(Collectors.toList());
	}

	@Override
	public EmployeeDto fetchEmployee(Integer id) {
		return employeeRepository.findById(id)
												.map(EmployeeMapper::convertToDto)
												.orElse(null); // or throw a custom exception 
	}

	@Override
	public List<EmployeeDto> saveAllEmployee(List<EmployeeDto> empDto) {
			
		List<Employee> collect = empDto.stream().map(EmployeeMapper::convertToEntity)
									 .collect(Collectors.toList());
			
		List<Employee> saveAll = employeeRepository.saveAll(collect);
			
			return saveAll.stream()
								.map(EmployeeMapper::convertToDto)
								.collect(Collectors.toList());
	}
	
	

	@Override 		
	public EmployeeDto saveEmployee(EmployeeDto dto) {
		Employee entity = EmployeeMapper.convertToEntity(dto);
		Employee save = employeeRepository.save(entity);
		return EmployeeMapper.convertToDto(save);
	}
	
	 @Override
	public Boolean emailUnique(String email) {
		 return employeeRepository.existsByEmail(email);
	}

	 
	 public String passwordRandom() {		 
		 return IntStream.range(0, 5)
	                .map(i -> {
	                    // Randomly choose to produce letter or digit
	                    if (ThreadLocalRandom.current().nextBoolean()) {
	                        // letter
	                        return CHARACTERS.charAt(random.nextInt(CHARACTERS.length()));
	                    } else {
	                        // digit
	                        return (char) ('0' + ThreadLocalRandom.current().nextInt(10));
	                    }
	                })
	                .collect(StringBuilder::new, StringBuilder::appendCodePoint, StringBuilder::append)
	                .toString();
	 }
	 
	 
	
}
