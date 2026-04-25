package com.example.demo.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;
public class JwtUtil {
	private static  final String SECRET="mysecretkeymysecretkeymysecretkey";
	
	private static final Key key=Keys.hmacShaKeyFor(SECRET.getBytes());
	
	
	public static String generateToken(String mobile,String role) {
		return Jwts.builder()
	            .setSubject(mobile)
	            .claim("role", role)   
	            .setIssuedAt(new Date())
	            .setExpiration(new Date(System.currentTimeMillis() + 3600000))
	            .signWith(key)
	            .compact();
	}
	
}
