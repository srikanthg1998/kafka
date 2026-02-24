package com.srikanth.controller;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import com.srikanth.model.Customer;

@RestController
@RequestMapping("/producer")
public class ProducerController {

	private final KafkaTemplate<String, Customer> kafkaTemplate;

	public ProducerController(KafkaTemplate<String, Customer> kafkaTemplate) {
		this.kafkaTemplate = kafkaTemplate;
	}

	@PostMapping("/send")
	public String sendMessage(@RequestBody Customer customer) {
		kafkaTemplate.send("srikanth-topic", customer);
		return "Message sent to Kafka";
	}
}