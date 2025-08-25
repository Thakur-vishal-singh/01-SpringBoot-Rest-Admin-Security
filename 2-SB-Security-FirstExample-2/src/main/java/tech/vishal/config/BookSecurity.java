package tech.vishal.config;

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

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class BookSecurity {
	
	PasswordEncoder passwordEncoder;
	
	@SneakyThrows
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {
		
		http.authorizeHttpRequests(authorize -> authorize
				.requestMatchers(HttpMethod.GET,"/bool/api/**").authenticated()
				.requestMatchers(HttpMethod.GET,"/book/api/allBook").hasRole("MANAGER")
				.requestMatchers(HttpMethod.DELETE,"/book/api/delete/**").hasAnyRole("MANAGER")
				.requestMatchers(HttpMethod.GET,"/book/api/allBook").hasAnyRole("ADMIN")
				);
		http.httpBasic(Customizer.withDefaults());
		return http.csrf(csrf -> csrf.disable()).build();
	}
	
	
	public UserDetailsService detailsService() {
		UserDetails admin = User.withUsername("jhon")
											.password(passwordEncoder().encode("jhon@143"))
											.roles("MANAGER").build();
		UserDetails manager = User.withUsername("mack")
													.password(passwordEncoder().encode("mack@143"))
													.roles("ADMIN").build();
		UserDetails user = User.withUsername("harry")
				.password(passwordEncoder().encode("harry@143"))
				.roles("USER").build();
		
		
		return new InMemoryUserDetailsManager(admin, manager, user);
	}
	
	
	public PasswordEncoder  passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	
	
	

}