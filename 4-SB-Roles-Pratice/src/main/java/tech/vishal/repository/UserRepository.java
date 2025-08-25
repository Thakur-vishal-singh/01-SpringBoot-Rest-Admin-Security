//package tech.vishal.repository;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;
//
//import tech.vishal.entity.UserEntity;
//
//@Repository
//public interface UserRepository extends JpaRepository<UserEntity ,Integer>{
//
//	boolean existByEmail(String email);
//	void deleteByEmail(String email);
//	UserEntity findByEmail(String email);
//	
//	
//}
package tech.vishal.repository;

import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import tech.vishal.entity.Roles;
import tech.vishal.entity.UserEntity;


public interface UserRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByEmail(String email);
    void deleteByEmail(String email);
    UserEntity findByEmail(String email);
    
    Page<UserEntity> findByEmailContainingIgnoreCase(String email, Pageable pageable);
    Page<UserEntity> findByRolesIn(Set<Roles> roles, Pageable pageable);

    Page<UserEntity> findByEmailContainingIgnoreCaseAndRolesIn(
        String email, Set<Roles> roles, Pageable pageable);

    Page<UserEntity> findByEmail(String email, Pageable pageable);
}
