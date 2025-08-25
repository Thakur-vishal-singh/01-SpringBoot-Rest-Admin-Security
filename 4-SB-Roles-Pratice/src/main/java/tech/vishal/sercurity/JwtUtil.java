package tech.vishal.sercurity;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import tech.vishal.exception.InvalidTokenException;
import tech.vishal.exception.TokenExpiredException;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class JwtUtil {
    private final String secret = "a2F3ZWhfd2VsbF9zZWNyZXRfa2V5XzEyMzQ1Njc4OTA=";
    private final long expiration = 1000 * 60 * 10;

    private Key getKey() {
        return Keys.hmacShaKeyFor(Base64.getDecoder().decode(secret));
    }

    public String generateToken(UserDetails u) {
        Map<String,Object> claims = new HashMap<>();
        claims.put("roles", u.getAuthorities().stream().map(Object::toString).collect(Collectors.toList()));
        return Jwts.builder()
                   .setClaims(claims)
                   .setSubject(u.getUsername())
                   .setIssuedAt(new Date())
                   .setExpiration(new Date(System.currentTimeMillis()+expiration))
                   .signWith(getKey())
                   .compact();
    }

    public Claims extractAll(String token) {
    	try {
        return Jwts.parserBuilder()
        				.setSigningKey(getKey()).
        				build()
        				.parseClaimsJws(token)
        				.getBody();
    	} catch (io.jsonwebtoken.ExpiredJwtException e) {
//            System.out.println("Token has expired: " + e.getMessage());
//            return null;
            throw new TokenExpiredException("JWT token has expired", e);
        } catch (io.jsonwebtoken.JwtException e) {
//            System.out.println("Invalid token: " + e.getMessage());
//            return null;
        	  throw new InvalidTokenException("Invalid JWT token", e);
        }
        
    }

//    public String extractUsername(String token) {
//        return extractAll(token).getSubject();
//    }
    public String extractUsername(String token) {
        Claims claims = extractAll(token);
        return claims != null ? claims.getSubject() : null;
    }


//    public boolean validate(String t, UserDetails ud) {
//        return extractUsername(t).equals(ud.getUsername()) && extractAll(t).getExpiration().after(new Date());
//    }
    public boolean validate(String token, UserDetails userDetails) {
        String username = extractUsername(token);
        Claims claims = extractAll(token);
        return username != null &&
               username.equals(userDetails.getUsername()) &&
               claims.getExpiration().after(new Date());
    }

}
