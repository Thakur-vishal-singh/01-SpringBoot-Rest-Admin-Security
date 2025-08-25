package tech.vishal.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import tech.vishal.entity.User;
import tech.vishal.repository.UserRepository;


@Service
public class CustomerUserDetailsService implements UserDetailsService {

	@Autowired
	private UserRepository repository;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		User user = repository.findByEmail(email)
//		if(user == null) { // i remove the if and add the optional class for better read  
		.orElseThrow(() -> new UsernameNotFoundException("User not found with email"+email));
		
		return new org.springframework.security.core.userdetails.User(user.getEmail(), user.getPassword(), Collections.emptyList());
	}
	
	
}
