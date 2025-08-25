package tech.vishal.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import tech.vishal.entity.Role;
import tech.vishal.entity.User;
import tech.vishal.repository.UserRepository;

@Configuration
@EnableMethodSecurity
public class SecurityConfig{

//    @Autowired
//    private CustomeUserDetailsService userDetailsService;

    @Bean
    public CommandLineRunner initSuperAdmin(UserRepository userRepo, PasswordEncoder encoder) {
        return args -> {
            if (userRepo.findByEmail("superadmin@example.com").isEmpty()) {
                User user = new User();
                user.setName("Super Admin");
                user.setEmail("superadmin@example.com");
                user.setPassword(encoder.encode("admin123"));
                user.setRole(Role.ROLE_SUPER_ADMIN);
                user.setNumber("1234567890");
                user.setSalary(50000);
                user.setAge(30);
                userRepo.save(user);
            }
        };
    }
    
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf ->csrf.disable())
        .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/register").permitAll()
                .requestMatchers("/api/auth/create").hasRole("SUPER_ADMIN")
                .requestMatchers("/api/users/**").authenticated()
            )
            .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
