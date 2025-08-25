package tech.vishal.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tech.vishal.entity.User;
import tech.vishal.repository.UserRepository;
import tech.vishal.response.AppResponse;
import tech.vishal.security.JwtUtil;
import tech.vishal.service.CustomerUserDetailsService;
import tech.vishal.service.UserService;
import tech.vishal.util.AppResponseUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

//    private final UserRepository userRepository; no need so remove 

	
	@Autowired private AuthenticationManager authenticationManager;
	@Autowired private JwtUtil jwtUtil;
	@Autowired private BCryptPasswordEncoder passwordEncoder;
	@Autowired private UserService userService;
	@Autowired private CustomerUserDetailsService customerUserDetailsService;


//    AuthController(UserRepository userRepository) {
//        this.userRepository = userRepository;
//    }  // this also no need remove like 32 line
	
	
	@PostMapping("/register")
	public ResponseEntity<AppResponse> register(@RequestBody User user){
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		 String registrationMessage = userService.register(user);
	        AppResponse response = AppResponseUtil.buildResponse(registrationMessage, HttpStatus.CREATED);
	        return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	
	
	 @PostMapping("/login")
	 public ResponseEntity<AppResponse> login(@RequestBody User loginData){
		 
		 authenticationManager.authenticate(
				 new UsernamePasswordAuthenticationToken(loginData.getEmail(), loginData.getPassword())
				 );
//		 UserDetails userDetails = new org.springframework.security.core.userdetails.User(
//				 loginData.getUserName(), loginData.getPassword(), Collections.emptyList()
//				 ); // this also load but here we are loading with the class called userDetails and User class both spring boot class not we created 
		 UserDetails userDetails = customerUserDetailsService.loadUserByUsername(loginData.getEmail());
		
		 String token = jwtUtil.generateToken(userDetails);
		 AppResponse response = AppResponseUtil.buildResponse("Login sucess. Token"+token,HttpStatus.OK);
		 return ResponseEntity.ok(response);
	 }
	 
	 // get all the user 
	 @GetMapping("/allUsers")
	 public ResponseEntity<List<User>> getAllUser(){
		 List<User> allUsers = userService.getAllUsers();
		 return ResponseEntity.ok(allUsers);
	 }
	 
	 
	 
	
	 
//	 @DeleteMapping("/delete")
//	    public ResponseEntity<String> deleteUser(HttpServletRequest request) {
//	        String token = request.getHeader("Authorization").substring(7);
//	        String userName = jwtUtil.extractUsername(token);
//	        String response = userService.deleteByUserEmail(userName);
//	        return ResponseEntity.ok(response);
//	    }         || this below is the better one 
	@DeleteMapping("/delete")
	public ResponseEntity<String> deleteUser() {
	    // Get authenticated username from SecurityContext
	    String userName = SecurityContextHolder.getContext().getAuthentication().getName();
	    String response = userService.deleteByUserEmail(userName);
	    return ResponseEntity.ok(response);
	    }/*
	 🛡️ Is this used in real-world projects?
✅ Yes, this is exactly how it's done for "user self-delete" endpoints:
 Token is verified.
 Username is extracted.
 User is deleted based on that.
No need to pass email or username from frontend — it all comes from the token. 🔐
	 */
	 
	 
	 
}
