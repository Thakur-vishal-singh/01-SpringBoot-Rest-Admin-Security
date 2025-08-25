package tech.vishal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tech.vishal.dto.UserDto;
import tech.vishal.entity.User;
import tech.vishal.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired private UserService userService;

 // Normal user registration
    @PostMapping("/register")
    public ResponseEntity<UserDto> register(@RequestBody UserDto userDto) {
        User register = userService.register(userDto);
        if(register!=null)
        return ResponseEntity.status(HttpStatus.CREATED).body(userDto);
        else
        	throw null;
    }
    
    // Super Admin creates Admin
    @PostMapping("/create")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
    	  User registerAdmin = userService.registerAdmin(userDto); // ✅ Use secure method
    	  if(registerAdmin!=null) 
        return ResponseEntity.status(HttpStatus.CREATED).body(userDto);
    	  else 
    		  return null;
    }


}
/*

super admin 
we should create it in sql with command or  program we can implements the commandlineRunner runner in sql we should do that 

SQL Query
=========

INSERT INTO users_all (
    id, name, email, password, role, number, salary, age, created_at
) VALUES (
    1, 'Super Admin', 'superadmin@example.com',
    '$2a$10$e0MYzXyjpJS7Pd0RVvHwHeFQ5Zv1vOW1qj8LrjsmWRqLJYZHkXWla',  -- password: admin123
    'ROLE_SUPER_ADMIN', '1234567890', 50000, 30, NOW()
);


PROGRAM  way not recommend
=========================
@Bean
    public CommandLineRunner initSuperAdmin(UserRepository userRepo, PasswordEncoder encoder) {
        return args -> {
            if (userRepo.findByEmail("superadmin@example.com").isEmpty()) {
                User user = new User();
                user.setName("Super Admin");
                user.setEmail("superadmin@example.com");
                user.setPassword(encoder.encode("admin123"));
                user.setRole(Role.ROLE_SUPER_ADMIN);
                user.setNumber("1234567890");
                user.setSalary(50000);
                user.setAge(30);
                userRepo.save(user);
            }
        };
    }
    



admin create 
POST http://localhost:8082/api/auth/create      ----------> to create the admin
{
  "name": "Admin",
  "email": "admin@example.com",
  "password": "admin123",
  "role": "ROLE_ADMIN",   <-- ⚠️ This line
  "number": "9876543210",
  "salary": 45000,
  "age": 28
}


POST http://localhost:8082/api/auth/register
{
  "name": "Ravi User",
  "email": "ravi@example.com",
  "password": "password123",
  "number": "9999999999",
  "salary": 30000,
  "age": 23
}









*/