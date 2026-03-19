package com.krishiai.auth.security;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private final Key key =
            Keys.hmacShaKeyFor("krishiai_super_secret_key_123456789".getBytes());
 // IMPORTANT: Keep this secret in application.properties and load it with @Value
    // Generate a 512-bit secret key: https://acte.ltd/utils/randomkeygen
//	@Value("${application.security.jwt.secret-key}")
//	private String SECRET_KEY;

    public String generateToken(String email){

        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+86400000))
                .signWith(key)
                .compact();
    }

    public String extractEmail(String token){

        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }
}