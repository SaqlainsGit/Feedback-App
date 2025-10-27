package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Topic;
import com.example.demo.service.TopicService;

@RestController
@RequestMapping("/topic")
public class TopicController {

	@Autowired
	private TopicService topicService;
	
	@PostMapping
	public ResponseEntity<Topic> addTopic(@RequestBody Topic topic, @RequestParam String email) {
		 
		 return ResponseEntity.ok(topicService.addTopic(topic, email));
	}
	
	@GetMapping
	public ResponseEntity<List<Topic>> getAllTopic(){
		List<Topic> topicList =  topicService.getAllTopic();
		return ResponseEntity.ok(topicList);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteTopic(@PathVariable Long id){
		topicService.deleteTopic(id);
		return ResponseEntity.ok("Deleted Successfully");
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Topic> updateTopic(@RequestBody Topic topic, @PathVariable Long id){
		return ResponseEntity.ok(topicService.updateTopic(id,topic));
	}
}
