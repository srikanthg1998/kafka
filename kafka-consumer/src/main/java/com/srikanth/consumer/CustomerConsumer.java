package com.srikanth.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.srikanth.model.Customer;

@Service
public class CustomerConsumer {

	@KafkaListener(topics = "srikanth-topic", groupId = "customer-group")
	public void consume(Customer customer) {
		System.out.println("Consumed Message: " + customer.getName() + " | " + customer.getEmail());
	}
}