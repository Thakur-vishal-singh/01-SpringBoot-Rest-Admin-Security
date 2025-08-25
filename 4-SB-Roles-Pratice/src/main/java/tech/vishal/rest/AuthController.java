package tech.vishal.rest;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import tech.vishal.entity.UserEntity;
import tech.vishal.sercurity.JwtUtil;
import tech.vishal.service.*;


@RestController @RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    @Autowired private UserService us;
    @Autowired private JwtUtil ju;
    @Autowired private CustomerUserDetailsService uds;
    @Autowired private BCryptPasswordEncoder enc;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserEntity u) {
        u.setPassword(enc.encode(u.getPassword()));
        return ResponseEntity.ok(us.register(u));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserEntity u) {
        UserDetails ud = uds.loadUserByUsername(u.getEmail());
        if (!enc.matches(u.getPassword(), ud.getPassword()))
            return ResponseEntity.status(401).body("Invalid");
        return ResponseEntity.ok(ju.generateToken(ud));
    }
}