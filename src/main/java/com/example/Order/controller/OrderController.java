package com.example.Order.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Order.entity.Order;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/order")
public class OrderController {

	@PostMapping("/createOrder")
	ResponseEntity<?> createorder(@RequestBody Order order) {
		return ResponseEntity.ok(null);
	}

	@PutMapping("update/{id}")
	ResponseEntity<?> updateOrder() {
		return null;
	}

	@DeleteMapping("delete/{id}")
	ResponseEntity<?> deleteOrder() {
		return null;
	}

}
