package com.example.demo.jwt;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.*;

@Component
public class JwtUtil {
	
	private String SECRET = "secret_key";
	
	public String generateToken(String email, List<String> roles) {
		return Jwts.builder()
				.setSubject(email)
				.claim("roles", roles)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 3600000))
				.signWith(SignatureAlgorithm.HS256, SECRET)
				.compact();
	}
	
	public String extractToken(String token) {
		return Jwts.parser().setSigningKey(SECRET).parseClaimsJws(token).getBody().getSubject();
	}
	
	public boolean isTokenValid(String email,String token) {
		return extractToken(token).equals(email);
	}

}
