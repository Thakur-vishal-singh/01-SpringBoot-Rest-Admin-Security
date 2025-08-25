package tech.vishal.security;

import java.security.Key;
import java.util.Date;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;


@Component
public class JwtUtil {

//    private final String SECRET_KEY = "secret_key_12345"; // security key    // You're decoding a plain string as if it were Base64, which will throw an error if this project is deployed. Fix by either:
	private final String SECRET_KEY = "a2F3ZWhfd2VsbF9zZWNyZXRfa2V5XzEyMzQ1Njc4OTA="; // 256-bit key
	private final long EXPIRATION = 1000 * 60 * 60; // 1 hour

    private Key getSignKey() { // generate the secret key into base64 
    	byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
    	return Keys.hmacShaKeyFor(keyBytes); // generate HMAC SHA KEY HMAC stands for Hash-based Message Authentication Code.
    }
    
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public boolean isTokenExpired(String token) {
        return extractAllClaims(token).getExpiration().before(new Date());
    }

    public boolean validateToken(String token, UserDetails userDetails) {
        String username = extractUsername(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    public String generateToken(UserDetails userDetails) {
        return Jwts.builder()
            .setSubject(userDetails.getUsername())
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
            .signWith(getSignKey(), SignatureAlgorithm.HS256)
            .compact();
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
            .setSigningKey(getSignKey())  // set the same signing key used during token generation 
            .build()
            .parseClaimsJws(token)
            .getBody();
    }
}

/*
 * 
 * 🧠 2. What is HMAC?

HMAC stands for Hash-based Message Authentication Code.
🔐 Purpose:

It is used to verify:

    the integrity of the data (not changed),

    and the authenticity (from trusted source).

🛠️ How JWT uses HMAC:

    JWT signs the token using a secret key and a hashing algorithm (like HS256).

    HS256 is HMAC using SHA-256 hashing.

    That’s what this line does:

.signWith(getSignKey(), SignatureAlgorithm.HS256)
 * 
 * 
 */
