package tech.vishal.config;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class AppSecurityConfig {

	PasswordEncoder encoder;
	
	@SneakyThrows
	public SecurityFilterChain securityFilterzChain(HttpSecurity http){
		
		http.authorizeHttpRequests(Auth -> Auth
				.requestMatchers("/Book/api/**").permitAll()
                .requestMatchers(HttpMethod.DELETE, "/delete/**").hasRole("MANAGER") // Corrected role name
                .requestMatchers(HttpMethod.GET, "/AllBook").hasRole("MANAGER") // Corrected role name
                .requestMatchers("/allBook").hasRole("ADMIN") // Corrected role name
                .anyRequest().authenticated() // Require authentication for all other requests
				).httpBasic(Customizer.withDefaults());
		http.csrf(csrf -> csrf.disable());
		return http.build();
	}
	
	public InMemoryUserDetailsManager detailsManager() {
		
		UserDetails Manager = User.withUsername("vishal")
													.password(encoder.encode("vishal"))
													.roles("MANAGER").build();
		
		UserDetails Admin = User.withUsername("Alice").password(encoder.encode("Alice")).roles("Admin").build();
		
		return new InMemoryUserDetailsManager(Manager, Admin);	
		}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	
	
}
