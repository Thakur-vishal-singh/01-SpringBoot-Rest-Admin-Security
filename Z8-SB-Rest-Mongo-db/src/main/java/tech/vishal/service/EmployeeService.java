package tech.vishal.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import tech.vishal.dto.RegisterRequest;
import tech.vishal.entity.Employee;
import tech.vishal.repository.EmployeeRepository;

@RequiredArgsConstructor
@Service
public class EmployeeService {

    private final EmployeeRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final SequenceGeneratorService sequenceGenerator;

    public String register(RegisterRequest request) {
        String branchCode = "DEL"; // You may take this from request later
        int joinYear = 2025;

        Employee employee = new Employee();
        employee.setId(generateCustomId(branchCode, joinYear));
        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setNumber(request.getNumber());
        employee.setRoles(request.getRoles());
        employee.setPassword(passwordEncoder.encode(request.getPassword()));

        repository.save(employee);
        return "User registered successfully!";
    }

    private String generateCustomId(String branchCode, int yearJoined) {
        long sequenceNumber = sequenceGenerator.generateSequence("employee_sequence");
        return branchCode + yearJoined + String.format("%08d", sequenceNumber);
    }
}
