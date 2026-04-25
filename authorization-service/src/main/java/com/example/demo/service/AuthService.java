package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.LoginRequest;
import com.example.demo.dto.RegisterRequest;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.util.JwtUtil;

@Service
public class AuthService {
	
	@Autowired
	private UserRepository repo;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public String register(RegisterRequest request) {

	    String mobile = request.getMobile();
	    String role = request.getRole().toUpperCase();

	    if(repo.existsByMobileAndRole(mobile, role)) {
	        throw new RuntimeException("User already registered with this role");
	    }

	    User user = new User();
	    user.setMobile(mobile);
	    user.setRole(role);

	    user.setPassword(passwordEncoder.encode(request.getPassword()));

	    repo.save(user);

	    return "User registered successfully";
	}

	public String login(LoginRequest request) {

	    String role = request.getRole();

	    if (role == null || role.isBlank()) {
	        throw new RuntimeException("Role is required");
	    }

	    User user = repo.findByMobileAndRole(
	            request.getMobile(),
	            role.toUpperCase()
	    ).orElseThrow(() -> new RuntimeException("User Not Found"));

	    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
	        throw new RuntimeException("Invalid password");
	    }

	    return JwtUtil.generateToken(user.getMobile(), user.getRole());
	}
}