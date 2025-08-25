package tech.vishal.controller;

import lombok.RequiredArgsConstructor;
import tech.vishal.dto.RegisterRequest;
import tech.vishal.entity.Employee;
import tech.vishal.repository.EmployeeRepository;
import tech.vishal.service.EmployeeService;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class EmployeeController {

    private final EmployeeService service;
    private final EmployeeRepository repository;

    // Register a new user
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return service.register(request);
    }

    // Admin: Get all users
    @GetMapping("/admin/employees")
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Manager or Admin: View specific employee by email
    @GetMapping("/manager/employee/{email}")
    public Employee getEmployeeByEmail(@PathVariable String email) {
        return repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    // Any logged-in user: view own profile
    @GetMapping("/profile")
    public Employee getMyProfile(Authentication authentication) {
        String email = authentication.getName(); // Gets logged-in user's email
        return repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome after login";
    }
}
