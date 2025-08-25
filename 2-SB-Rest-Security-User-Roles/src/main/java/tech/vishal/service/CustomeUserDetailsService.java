package tech.vishal.service;

import org.springframework.security.core.userdetails.UserDetails;

public interface CustomeUserDetailsService {

    public UserDetails loadUserByUsername(String username);
	
}
