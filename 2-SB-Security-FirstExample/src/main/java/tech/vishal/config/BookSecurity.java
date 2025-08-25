package tech.vishal.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
public class BookSecurity {

	
//	@Autowired
//	PasswordEncoder passwordEncoder;
	// this class have the encode method 
	
	@Bean // securityFilterChain is the interface so we should return the implementation class that is the HttpSecurity
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		// Customizer is the function interface it is the call back interface which return the no result 
		http.authorizeHttpRequests(
				authorize -> authorize.requestMatchers(HttpMethod.GET,"/book/api/**","/book/api/allBook").permitAll()
												  .requestMatchers(HttpMethod.DELETE,"book/api/delete/**").hasAnyRole("ADMIN")
												  .requestMatchers(HttpMethod.POST,"/saveBook").hasAnyRole("MANAGER") // requestMatchers(("/saveBook").hasAnyRole("MANAGER") sir did this to this method
												  .anyRequest().authenticated()
				)
//				.httpBasic(Customizer.withDefaults()) // The browser shows a popup dialog box for the user to enter their username and password (like a JavaScript alert() prompt).
//				.csrf().disable();  // this is old which deprecated new one is blow comment code 
//		return http.build();
		.formLogin(Customizer.withDefaults());
		http.csrf(csrf -> csrf.disable()); // ✅ Modern way to disable CSRF
		return http.build();
	}
	
	@Bean
	public UserDetailsService userDetails() {
// 						userName,password,  PasswordEncoder have encode method that will store in hasCode,   Role for the access it 
		UserDetails admin = User.withUsername("Jhon")
												.password(passwordEncoder().encode("jhon@123"))
												.roles("ADMIN")
												.build();
//		 it has the saltvalue and that hasCode apply for the two times we will get the 128 bit hasCode for this that will store in the db 
		UserDetails manager = User.withUsername("Alice")
													.password(passwordEncoder().encode("Alice@123"))
													.roles("MANAGER")
													.build();
		return new InMemoryUserDetailsManager(admin, manager);
	}
	
	
	@Bean // this we creating the and do here we do the Autowired 
	public PasswordEncoder passwordEncoder() {  // it's an interface  we should return the implementation class called BCryptPasswordEncoder();
		return new BCryptPasswordEncoder(); //  
	}
	
	
	
	
}
