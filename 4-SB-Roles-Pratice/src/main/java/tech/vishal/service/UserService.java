//package tech.vishal.service;
//
//import java.util.List;
//
//import tech.vishal.entity.UserEntity;
//
//public interface UserService {
//
//	String register(UserEntity user);
//	String deleteByUserEmail(String email);
//	List<UserEntity> getAllUser();
//	UserEntity findByEmail(String email);
//	
//	
//	// admin and manager create method 
//	String createManager(UserEntity user);
//	String createAdmin(UserEntity user);
//	
//}
package tech.vishal.service;

import tech.vishal.entity.UserEntity;
import java.util.List;

import org.springframework.data.domain.Page;

public interface UserService {
    String register(UserEntity u);
    String deleteByEmail(String target, String byEmail);
    List<UserEntity> getAllUser();
    UserEntity findByEmail(String email);
    String createAdmin(UserEntity u, String byEmail);
    String createManager(UserEntity u, String byEmail);
//    public Page<UserEntity> searchUsers(String email, int page, int size);
    Page<UserEntity> searchUsers(String email, int page, int size, String requesterEmail);

}
