package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Feedback;
import com.example.demo.repository.FeedbackRepository;

@Service
public class FeedbackService {

	@Autowired
	private FeedbackRepository feedbackRepository;
	
	public Feedback addFeedback(Feedback feedback) {	
		return feedbackRepository.save(feedback);
	}

	public List<Feedback> getAllFeedback() {
		return feedbackRepository.findAll();
	}

	public List<Feedback> getByUser(String email) {
		return feedbackRepository.findByUserEmail(email);
	}

	public List<Feedback> getByTopic(Long id) {
		return feedbackRepository.findByTopicId(id);
	}

}
