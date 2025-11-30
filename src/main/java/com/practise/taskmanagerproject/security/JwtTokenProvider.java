package com.practise.taskmanagerproject.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.practise.taskmanagerproject.exceptions.ApiException;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.SignatureAlgorithm;

@Component
public class JwtTokenProvider {

    // Must be at least 64 bytes for HS512
    private static final String SECRET = 
        "ThisIsAReallyStrongSecretKeyThatIsAtLeast64BytesLongForHS512Signing!!";

    private final SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());

    private final long EXPIRATION_MS = 3600000; // 1 hour

    public String generateToken(Authentication authentication) {

        String username = authentication.getName();

        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + EXPIRATION_MS);

        return Jwts.builder()
                .setSubject(username)         
                .setIssuedAt(now)             
                .setExpiration(expiryDate)    
                .signWith(key, SignatureAlgorithm.HS512)  
                .compact();
    }
    
    public String getEmailFromToken(String token) {

        SecretKey key = Keys.hmacShaKeyFor(
            "ThisIsAReallyStrongSecretKeyThatIsAtLeast64BytesLongForHS512Signing!!".getBytes()
        );

        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject(); 
    }
    
    public boolean validateToken(String token, UserDetails userDetails) {
    	try {
    		Jwts.parserBuilder()
            .setSigningKey(key)
            .build()
            .parseClaimsJws(token);
    		return true;
    	}catch(Exception e) {
    		throw new ApiException("Toke issue: " + e.getMessage());
    	}
    }
}
