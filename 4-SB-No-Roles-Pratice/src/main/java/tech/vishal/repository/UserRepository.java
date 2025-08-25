package tech.vishal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import tech.vishal.entity.User;
import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Integer> {


	Boolean existsByEmail(String email);
	
	void deleteByEmail(String email); 
	
//	List<User> findByUserName(String userName);
	
//	 User findByEmail(String email);
	Optional<User> findByEmail(String email);
	
	
}
