package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	public String register(User user) {
		 user.setPassword(passwordEncoder.encode(user.getPassword()));
		 user.setRole("ROLE_USER");
		 userRepository.save(user);
		 return "User Registered Successfully";
	}
	

	public User login(String email, String password) {
		User user = userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("User not found"));
		if(!passwordEncoder.matches(password, user.getPassword())) {
			throw new RuntimeException("Invalid Credentials");
		}
		return user;
	}


	public String adminRegister(User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setRole("ROLE_ADMIN");
		 userRepository.save(user);
		 return "Admin Registered Successfully";
	}

}
