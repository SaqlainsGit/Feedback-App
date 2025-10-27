package com.example.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.jwt.JwtUtil;
import com.example.demo.model.AuthRequest;
import com.example.demo.model.User;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/auth")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@PostMapping("/register")
	public ResponseEntity<String> regitser(@RequestBody User user) {
		return ResponseEntity.ok(userService.register(user));
	}
	
	@PostMapping("/register/admin")
	public ResponseEntity<String> adminRegister(@RequestBody User user){
		return ResponseEntity.ok(userService.adminRegister(user)) ;
	}
	
	@PostMapping("/login")
	public ResponseEntity<Map<String, String>> login(@RequestBody AuthRequest request) {
		User user = userService.login(request.getEmail(),request.getPassword());
		List<String> roles = List.of("ROLE_USER"); // Or your dynamic user roles
		String token = jwtUtil.generateToken(user.getEmail(), roles); // ✅ Correct call

		Map<String, String> res = new HashMap<>();
		
		res.put("token", token);
		res.put("role", user.getRole());
		res.put("email", user.getEmail());
		return ResponseEntity.ok(res);
	}
}
