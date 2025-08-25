//
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//
//import tech.vishal.entity.UserEntity;
//import tech.vishal.exception.UserAlreadyExitException;
//import tech.vishal.exception.UserNotFoundException;
//import tech.vishal.repository.UserRepository;
//
//public class UserServiceImpl implements UserService{
//
//		
//	@Autowired private UserRepository repository;
//	@Autowired private BCryptPasswordEncoder passwordEncoder;
//	
//	@Override
//	public String register(UserEntity user) {
//		if(repository.existByEmail(user.getEmail())){
//			throw new UserAlreadyExitException("User email Already exists"+user.getEmail());
//		}
//		user.setPassword(passwordEncoder.encode(user.getPassword()));
//		repository.save(user);
//		return "Registered successfully"+user.getRoles();
//	}
//
//	@Override
//	public String deleteByUserEmail(String email) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//
//	@Override
//	public List<UserEntity> getAllUser() {
//		List<UserEntity> all = repository.findAll();
//		if(all.isEmpty()) throw new UserNotFoundException("No User found");
//		return all;
//	}
//
//	@Override
//	public UserEntity findByEmail(String email) {
//		return Optional.ofNullable(repository.findByEmail(email))
//				.orElseThrow(()-> new UserNotFoundException(email+"User not found"));
//	}
//
//	@Override
//	public String createManager(UserEntity user) {
//		UserEntit
//		return null;
//	}
//
//	@Override
//	public String createAdmin(UserEntity user) {
//		// TODO Auto-generated method stub
//		return null;
//	}
//	
//	
//}

package tech.vishal.service;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import tech.vishal.entity.Roles; // Make sure to import the Roles enum
import tech.vishal.entity.UserEntity;
import tech.vishal.exception.AccessDeniedCustomException;
import tech.vishal.exception.UserAlreadyExistException;
import tech.vishal.exception.UserNotFoundException;
import tech.vishal.repository.UserRepository;


@Service @Transactional
public class UserServiceImpl implements UserService {
    @Autowired private UserRepository repo;

    @Override
    public String register(UserEntity u) {
        if (repo.existsByEmail(u.getEmail()))
            throw new UserAlreadyExistException(u.getEmail() + " exists");
        else {
        u.setRoles(Collections.singleton(Roles.ROLE_USER)); // Use Roles.ROLE_USER
        repo.save(u);
        return "user Registered succefully with the role "+Roles.ROLE_USER;
        }
    }
    
    
    

    @Override
    public String deleteByEmail(String target, String byEmail) {
        UserEntity actor = findByEmail(byEmail);
        UserEntity targetUser = findByEmail(target);
        Set<Roles> actorRoles = actor.getRoles();
        Set<Roles> targetRoles = targetUser.getRoles();
        // Validate permissions based on roles
        validateDeletionPermissions(actor, targetUser, actorRoles, targetRoles);
        // Perform the deletion
        repo.deleteByEmail(target);
        return "Deleted  user" + target;
    }
    
    
    private void validateDeletionPermissions(UserEntity actor, UserEntity targetUser, Set<Roles> actorRoles, Set<Roles> targetRoles) {
        if (actorRoles.contains(Roles.ROLE_SUPER_ADMIN)) {
            return; // Super Admin can delete anyone
        }
        
        if (actorRoles.contains(Roles.ROLE_MANAGER)) {
            if (targetRoles.contains(Roles.ROLE_MANAGER) || targetRoles.contains(Roles.ROLE_SUPER_ADMIN)) {
                throw new AccessDeniedCustomException("Managers cannot delete peers or superiors");
            }
            return;
        }
        
        if (actorRoles.contains(Roles.ROLE_ADMIN)) {
            if (targetRoles.stream().anyMatch(role -> role == Roles.ROLE_ADMIN || role == Roles.ROLE_MANAGER || role == Roles.ROLE_SUPER_ADMIN)) {
                throw new AccessDeniedCustomException("Admin cannot delete peers or above");
            }
            return; // Admins can delete users below their role
        }
        
        
        if (actorRoles.contains(Roles.ROLE_USER)) {
            if (!actor.getEmail().equals(targetUser.getEmail())) {
                throw new AccessDeniedCustomException("Users can delete only themselves");
            }
            return; // Users can delete themselves
        }
        throw new AccessDeniedCustomException("Not authorized"); // No valid role found
    }

    
    
    
    
    @Override
    public String createAdmin(UserEntity u, String byEmail) {
        UserEntity actor = findByEmail(byEmail);
        if (!actor.getRoles().contains(Roles.ROLE_MANAGER) && !actor.getRoles().contains(Roles.ROLE_SUPER_ADMIN)) {
            throw new AccessDeniedCustomException("Only Manager or SuperAdmin can create Admin");
        }
        if (repo.existsByEmail(u.getEmail())) {
            throw new UserAlreadyExistException("Email exists");
        }
        u.setRoles(Collections.singleton(Roles.ROLE_ADMIN)); // Use Roles.ROLE_ADMIN
        repo.save(u);
        return "Admin created";
    }

    
    
    @Override
    public String createManager(UserEntity u, String byEmail) {
        UserEntity actor = findByEmail(byEmail);
        if (!actor.getRoles().contains(Roles.ROLE_SUPER_ADMIN)) {
            throw new AccessDeniedCustomException("Only SuperAdmin can create Manager");
        }
        if (repo.existsByEmail(u.getEmail())) {
            throw new UserAlreadyExistException("Email exists");
        }
        u.setRoles(Collections.singleton(Roles.ROLE_MANAGER)); // Use Roles.ROLE_MANAGER
        repo.save(u);
        return "Manager created successfully";
    }

    
    
    @Override
    public List<UserEntity> getAllUser() {
        List<UserEntity> all = repo.findAll();
        if (all.isEmpty()) throw new UserNotFoundException("No users Found");
        return all;
    }

    
    
    @Override
    public UserEntity findByEmail(String email) {
        UserEntity u = repo.findByEmail(email);
        if (u == null) throw new UserNotFoundException(email + " user not found");
        return u;
    }
  
//    @Override
//    public Page<UserEntity> searchUsers(String email, int page, int size) {
//        Pageable pageable = PageRequest.of(page, size);
//        return repo.findByEmailContainingIgnoreCase(email, pageable);
//    }
    @Override
    public Page<UserEntity> searchUsers(String searchEmail, int page, int size, String requesterEmail) {
        UserEntity requester = findByEmail(requesterEmail);
        Set<Roles> requesterRoles = requester.getRoles();
        Pageable pageable = PageRequest.of(page, size);

        if (searchEmail == null || searchEmail.trim().isEmpty()) {
            // role-based filter for "all"
            if (requesterRoles.contains(Roles.ROLE_SUPER_ADMIN)) {
                return repo.findAll(pageable);
            } else if (requesterRoles.contains(Roles.ROLE_MANAGER)) {
                return repo.findByRolesIn(Set.of(Roles.ROLE_ADMIN, Roles.ROLE_USER), pageable);
            } else if (requesterRoles.contains(Roles.ROLE_ADMIN)) {
                return repo.findByRolesIn(Set.of(Roles.ROLE_USER), pageable);
            } else {
                return repo.findByEmail(requester.getEmail(), pageable); // user sees only themselves
            }
        }

        // when searching by email
        if (requesterRoles.contains(Roles.ROLE_SUPER_ADMIN)) {
            return repo.findByEmailContainingIgnoreCase(searchEmail, pageable);
        } else if (requesterRoles.contains(Roles.ROLE_MANAGER)) {
            return repo.findByEmailContainingIgnoreCaseAndRolesIn(searchEmail, Set.of(Roles.ROLE_ADMIN, Roles.ROLE_USER), pageable);
        } else if (requesterRoles.contains(Roles.ROLE_ADMIN)) {
            return repo.findByEmailContainingIgnoreCaseAndRolesIn(searchEmail, Set.of(Roles.ROLE_USER), pageable);
        } else {
            // only return self if matches
            if (requester.getEmail().toLowerCase().contains(searchEmail.toLowerCase())) {
                return repo.findByEmail(requester.getEmail(), pageable);
            } else {
                return Page.empty(); // no result for user
            }
        }
    }
    
    
}
