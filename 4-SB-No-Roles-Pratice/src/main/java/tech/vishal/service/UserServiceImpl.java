package tech.vishal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import tech.vishal.entity.User;
import tech.vishal.exception.UserAlreadyExitException;
import tech.vishal.exception.UserNotFoundException;
import tech.vishal.repository.UserRepository;
import tech.vishal.response.AppResponse;
import tech.vishal.util.AppResponseUtil;

@Transactional
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repository;

//    @Override
//    public String deleteByUserEmail(String email) {
//        Boolean existsByEmail = repository.existsByEmail(email);
//        if (!existsByEmail) {
//            throw new UserNotFoundException("User not found: " + email);
//        }
//        repository.deleteByEmail(email);
//        return "User deleted successfully: " + email;
//    }						|| this is better then above method handle with optional class to handle the null better 
    @Override
    public String deleteByUserEmail(String email) {
        User user = repository.findByEmail(email)
            .orElseThrow(() -> new UserNotFoundException("User not found: " + email));
        
        repository.delete(user);
        return "User deleted successfully: " + email;
    }


    
    @Override
    public String register(User userData) {
        // Check if the email already exists
        Boolean existsByEmail = repository.existsByEmail(userData.getEmail());
        if (existsByEmail != null && existsByEmail) {
            throw new UserAlreadyExitException("User email already exists: " + userData.getEmail());
        }
        repository.save(userData);
        return "User registered successfully: " + userData.getEmail();
    }
    
    
    @Override
    public List<User> getAllUsers() {
    	List<User> all = repository.findAll();
    	if(all.isEmpty()) {
    		throw new UserNotFoundException("No User Found.");
    	}
    	return all;
    }
    
}
