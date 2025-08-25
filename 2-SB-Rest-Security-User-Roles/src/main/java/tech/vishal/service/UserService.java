package tech.vishal.service;

import java.util.List;

import tech.vishal.dto.UserDto;
import tech.vishal.entity.User;

public interface UserService {

	public void deleteUser(Long id, User currentUser);
	
	public List<User> getAllUsers();
	
	User register(UserDto dto);                          // for user registration
	
	User registerAdmin(UserDto dto);                     // only call able by SUPER_ADMIN
    
	public User findByEmail(String email);
	
}
