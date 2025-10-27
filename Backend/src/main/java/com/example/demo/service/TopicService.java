package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Topic;
import com.example.demo.repository.TopicRepository;

@Service
public class TopicService {

	@Autowired
	private TopicRepository topicRepository;
	
	public Topic addTopic(Topic topic, String email) {
		topic.setCreatedBy(email);
		return topicRepository.save(topic);
		
	}

	public List<Topic> getAllTopic() {
		return topicRepository.findAll();
	}

	public void deleteTopic(Long id) {
		 topicRepository.deleteById(id);
	}

	public Topic updateTopic(Long id, Topic updatedTopic) {
		Topic selectedTopic = topicRepository.findById(id).orElseThrow(() -> new RuntimeException("Topic does not exists"));
		selectedTopic.setTitle(updatedTopic.getTitle());
		selectedTopic.setDescription(updatedTopic.getDescription());
		return topicRepository.save(selectedTopic);
	}
	
	
	
	

}
