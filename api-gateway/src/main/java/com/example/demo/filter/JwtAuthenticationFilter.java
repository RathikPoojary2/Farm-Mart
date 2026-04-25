package com.example.demo.filter;

import io.jsonwebtoken.Claims; 
import io.jsonwebtoken.Jwts; 
import io.jsonwebtoken.security.Keys;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory; 
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
@Component
public class JwtAuthenticationFilter extends AbstractGatewayFilterFactory<JwtAuthenticationFilter.Config>{ 
	private static final String SECRET = "mysecretkeymysecretkeymysecretkey";
	private final SecretKey key = Keys.hmacShaKeyFor(SECRET.getBytes());
	public JwtAuthenticationFilter() {
		super(Config.class); 
		}
	public static class Config {
		
	}
	@Override public GatewayFilter apply(Config config) { 
		return (exchange, chain) -> { String path = exchange.getRequest().getURI().getPath();
		if (path.contains("/auth")) {
			return chain.filter(exchange);
			}
		String authHeader = exchange.getRequest().getHeaders().getFirst("Authorization");
		if (authHeader == null || !authHeader.startsWith("Bearer ")) { 
			exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
			return exchange.getResponse().setComplete();
			}
		try {
			String token = authHeader.substring(7);
			Claims claims = Jwts.parserBuilder() .setSigningKey(key) .build() .parseClaimsJws(token) .getBody();
			String role = claims.get("role", String.class); 
			if (path.contains("/products/add") && !role.equals("FARMER")) { 
				exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
				return exchange.getResponse().setComplete(); 
				} 
			if (path.contains("/orders") && !role.equals("CUSTOMER")) {
				exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
				return exchange.getResponse().setComplete();
				} 
			if (path.contains("/delivery") && !role.equals("DELIVERY")) { 
				exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
				return exchange.getResponse().setComplete();
				}
			} 
		catch (Exception e) {
			exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
			return exchange.getResponse().setComplete(); 
			}
		return chain.filter(exchange);
		};
		}
	}
