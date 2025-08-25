package tech.vishal.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.RequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		return http.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(auth -> auth
						.requestMatchers(HttpMethod.GET,"/product/api/**").permitAll()
						.requestMatchers(HttpMethod.POST,"/product/api/saveProduct").hasRole("Manager")
						.requestMatchers(HttpMethod.GET,"/product/api/allProduct").hasRole("Manager")
						.requestMatchers(HttpMethod.DELETE,"/product/api/delete/**").hasRole("Admin")
						)
				.build();
	}
	
}
