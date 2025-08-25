package tech.vishal.sercurity;


import java.io.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import tech.vishal.service.CustomerUserDetailsService;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    @Autowired private JwtUtil jwtUtil;
    @Autowired private CustomerUserDetailsService uds;

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)throws ServletException, IOException {
     
    	String h = req.getHeader("Authorization");
        
    	if (h != null && h.startsWith("Bearer ")) {
            String t = h.substring(7);
            String u = jwtUtil.extractUsername(t);
            if (u != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails ud = uds.loadUserByUsername(u);
                if (jwtUtil.validate(t, ud)) {
                    UsernamePasswordAuthenticationToken at = new UsernamePasswordAuthenticationToken(
                        ud, null, ud.getAuthorities());
                    at.setDetails(new WebAuthenticationDetailsSource().buildDetails(req));
                    SecurityContextHolder.getContext().setAuthentication(at);
                }
            }
        }
        chain.doFilter(req, res);
    }
}
