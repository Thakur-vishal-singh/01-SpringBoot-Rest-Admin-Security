package tech.vishal;

import java.util.Base64;
import java.util.Base64.Encoder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class Z9DeleteLaterPracticeApplication {

	
    private static final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
	
	public static void main(String[] args) {
		SpringApplication.run(Z9DeleteLaterPracticeApplication.class, args);
				
//		$2a$10$nIMVaTfN/RfriT13EtxoYeZE4DY1pvioAw/fddNGhp/AnKJ6P48p6
		
//		String hashedPasswordFromDb = "$2a$10$EIXZ5Z1Z1Z1Z1Z1Z1Z1Z1uO1Z1Z1Z1Z1Z1Z1Z1Z1Z1Z1Z1Z1Z1Z1"; // Example hash
  
		String hashedPasswordFromDb = "$2a$10$nIMVaTfN/RfriT13EtxoYeZE4DY1pvioAw/fddNGhp/AnKJ6P48p6";
				
		// User input password
        String userInputPassword = "vishal@143";
      
        // Verify the password
        boolean isMatch =  Z9DeleteLaterPracticeApplication.verifyPassword(userInputPassword, hashedPasswordFromDb);
        System.out.println("Password matches: " + isMatch);
		
	}
	
	 public static boolean verifyPassword(String rawPassword, String hashedPassword) {
	        return passwordEncoder.matches(rawPassword, hashedPassword);
	    }
	

	
	
}
