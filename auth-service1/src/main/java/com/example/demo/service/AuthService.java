package com.example.demo.service;



import org.springframework.beans.factory.annotation.Autowired;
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
	
	public String register(RegisterRequest request) {
		
		if(repo.existsByMobile(request.getMobile())) {
			throw new RuntimeException("User already registered with this mobile number");
		}
		User user=new User();
		user.setMobile(request.getMobile());
		user.setPassword(request.getPassword());
		user.setRole(request.getRole());
		
		repo.save(user);
		return "User registered successfully";
	}
	
	public String login(LoginRequest request) {
		
		User user=repo.findByMobile(request.getMobile())
				.orElseThrow(()-> new RuntimeException("User Not Found"));
		
		if(!user.getPassword().equals(request.getPassword())) {
			throw new RuntimeException("Invalid password");
		}
		return JwtUtil.generateToken(user.getMobile(),user.getRole());
		
	}

}
