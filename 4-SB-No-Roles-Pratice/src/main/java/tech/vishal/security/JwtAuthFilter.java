package tech.vishal.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tech.vishal.service.CustomerUserDetailsService;


@Component
public class JwtAuthFilter extends OncePerRequestFilter{

	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private CustomerUserDetailsService userService;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		final String authHeader = request.getHeader("Authorization");
		final String jwt;
		final String userName;
		
		if(authHeader ==null ||  !authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response); // ✅ Skip if no token
			return;
		}
		
		 jwt = authHeader.substring(7);
	     userName = jwtUtil.extractUsername(jwt);
		
		if(userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {
			
//			var userDetails = userService.loadUserByUsername(userName);
//			  									 || both are same return type store is different 
			UserDetails userDetails = userService.loadUserByUsername(userName);
		
			if(jwtUtil.validateToken(jwt, userDetails)) {
//				var authToken = new UsernamePasswordAuthenticationToken(userName,null, userDetails.getAuthorities());
//												   || both are same return type store is different 
				UsernamePasswordAuthenticationToken authToken = 
						new UsernamePasswordAuthenticationToken(userDetails,null, userDetails.getAuthorities());

				authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(authToken);
			}
		}
		filterChain.doFilter(request, response);
	}
	
}
