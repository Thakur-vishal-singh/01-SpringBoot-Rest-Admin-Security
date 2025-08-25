package tech.vishal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import tech.vishal.dto.UserDto;
import tech.vishal.entity.Role;
import tech.vishal.entity.User;
import tech.vishal.mapper.MapStruct;
import tech.vishal.mapper.ObjectMap;
import tech.vishal.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	@Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    public User register(UserDto dto) {
//        User user = new User();
//        user.setName(dto.name);
//        user.setEmail(dto.email);
//        user.setPassword(passwordEncoder.encode(dto.password));
//        if (dto.role == null) {
//            user.setRole(Role.ROLE_USER);
//        } else {
//            user.setRole(dto.role);
//        }
//        user.setNumber(dto.number);
//        user.setSalary(dto.salary);
//        user.setAge(dto.age);
//        return userRepository.save(user);
    	User user = User.builder()
    							.name(dto.getName())
    							.email(dto.getEmail())
    							.password(passwordEncoder.encode(dto.getPassword()))
    							.role(dto.getRole() !=null ? dto.getRole() : Role.ROLE_USER) // this also same as the if else condition like first condition dto.getRole() != null ? if block dto.getMethod() : else block Role.ROLE_USER
//    							.role(if(dto.getRole()!=null)dto.getRole() else Role.ROLE_USER) we cannot set if condition into method argument :::: method call , values , ternary expressions are allow 
    							.number(dto.getNumber())
    							.salary(dto.getSalary())
    							.age(dto.getAge())
    							.build();
    	
    	return userRepository.save(user);
    			
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void deleteUser(Long id, User currentUser) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found"));
        if (currentUser.getRole() == Role.ROLE_ADMIN &&
            user.getRole() != Role.ROLE_USER) {
            throw new AccessDeniedException("Admins can only delete USERS");
        }
        if (currentUser.getRole() == Role.ROLE_SUPER_ADMIN) {
            userRepository.delete(user);
        }
    }
    
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

	@Override
	public User registerAdmin(UserDto dto) {
//		  User user = new User();
//	        user.setName(dto.name);
//	        user.setEmail(dto.email);
//	        user.setPassword(passwordEncoder.encode(dto.password));
//	        user.setRole(Role.ROLE_ADMIN);  // ✅ Force ADMIN role
//	        user.setNumber(dto.number);
//	        user.setSalary(dto.salary);
//	        user.setAge(dto.age);
//		return userRepository.save(user);
		
		
//		this is done Object mapper
//		User convertToEntity = ObjectMap.convertToEntity(dto);
//		convertToEntity.setPassword(passwordEncoder.encode(convertToEntity.getPassword()));
//		convertToEntity.setRole(Role.ROLE_ADMIN);
//	    return userRepository.save(convertToEntity);
		
//		this is done in ModelStruct
		
		User convertToUser = MapStruct.INSTANCE.convertToUser(dto);
		String encode = passwordEncoder.encode(convertToUser.getPassword());
		convertToUser.setPassword(encode);
		return userRepository.save(convertToUser);
		
	}

    
}

