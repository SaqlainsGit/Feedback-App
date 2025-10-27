package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Feedback;
import com.example.demo.service.FeedbackService;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

	@Autowired
	private FeedbackService feedbackService;
	
	@PostMapping
	public ResponseEntity<Feedback> addFeedback(@RequestBody Feedback feedback) {
		return ResponseEntity.ok( feedbackService.addFeedback(feedback));
		 
	}
	
	@GetMapping
	public ResponseEntity<List<Feedback>> getAllFeedback(){
		return ResponseEntity.ok(feedbackService.getAllFeedback());
	}
	
	@GetMapping("/user/{email}")
	public ResponseEntity<List<Feedback>> getByUser(@PathVariable String email) {
		return ResponseEntity.ok(feedbackService.getByUser(email));
	}
	
	@GetMapping("/topic/{topicId}")
		public ResponseEntity<List<Feedback>> getByTopic (@PathVariable Long topicId) {
		return ResponseEntity.ok(feedbackService.getByTopic(topicId));
	}
	
}
