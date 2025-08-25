package tech.vishal.rest;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import tech.vishal.entity.UserEntity;
import tech.vishal.repository.UserRepository;
import tech.vishal.service.UserService;

@RestController @RequestMapping("/user")
@CrossOrigin(origins = "*")
public class UserController {


	@Autowired private UserService us;
	@Autowired private UserRepository repo;
    @Autowired private BCryptPasswordEncoder enc;
	

    @GetMapping("/all")
    public ResponseEntity<List<UserEntity>> getAll(Principal p) {
        return ResponseEntity.ok(us.getAllUser());
    }

    @DeleteMapping("/{target}")
    public ResponseEntity<String> delete(@PathVariable String target, Principal p) {
        return ResponseEntity.ok(us.deleteByEmail(target, p.getName()));
    }

    @PostMapping("/create/admin")
    public ResponseEntity<String> newAdmin(@RequestBody UserEntity u, Principal p) {
    	u.setPassword(enc.encode(u.getPassword()));
        return ResponseEntity.ok(us.createAdmin(u, p.getName()));
    }

    @PostMapping("/create/manager")
    public ResponseEntity<String> newMgr(@RequestBody UserEntity u, Principal p) {
    	u.setPassword(enc.encode(u.getPassword()));
        return ResponseEntity.ok(us.createManager(u, p.getName()));
    }

    @GetMapping("/me")
    public ResponseEntity<UserEntity> me(Principal p) {
        return ResponseEntity.ok(us.findByEmail(p.getName()));
    }
    
//    @GetMapping("/search")
//    public ResponseEntity<Page<UserEntity>> searchUsers(
//        @RequestParam(required = false) String email,
//        @RequestParam(defaultValue = "0") int page,
//        @RequestParam(defaultValue = "5") int size
//    ) {
//        Pageable pageable = PageRequest.of(page, size);
//
//        if (email == null || email.trim().isEmpty()) {
//            return ResponseEntity.ok(repo.findAll(pageable)); // ✅ return all
//        }
//
//        return ResponseEntity.ok(repo.findByEmailContainingIgnoreCase(email, pageable));
//    }
    @GetMapping("/search")
    public ResponseEntity<Page<UserEntity>> searchUsers(
        @RequestParam(required = false) String email,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        Principal p
    ) {
        return ResponseEntity.ok(us.searchUsers(email, page, size, p.getName()));
    }



    
    
}
