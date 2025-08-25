package tech.vishal.service;

import java.util.List;

import tech.vishal.entity.User;
import tech.vishal.response.AppResponse;

public interface UserService {
	
	String register(User user);
	
	String deleteByUserEmail(String email);
	
	List<User> getAllUsers();
    
}
