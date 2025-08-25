package tech.vishal.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import tech.vishal.entity.Roles;
import tech.vishal.entity.UserEntity;
import tech.vishal.repository.UserRepository;
import java.util.stream.Collectors;

@Service
public class CustomerUserDetailsService implements UserDetailsService {
    @Autowired private UserRepository repo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserEntity u = repo.findByEmail(email);
        if (u == null) throw new UsernameNotFoundException(email+" not found");
        return new org.springframework.security.core.userdetails.User(
            u.getEmail(),
            u.getPassword(),
            u.getRoles().stream()
             .map(Roles::name)
             .map(SimpleGrantedAuthority::new)
             .collect(Collectors.toSet())
        );
    }
}
