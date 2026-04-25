package com.example.Order.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Order.dto.OrderDTO;
import com.example.Order.entity.Order;
import com.example.Order.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {
	
	@Autowired
	private OrderService orderService;

	@PostMapping("/createOrder")
	ResponseEntity<?> createOrders(@RequestBody OrderDTO orders) {

		return orderService.createOrders(orders);
	}

	@PutMapping("update/{id}")
	ResponseEntity<?> updateOrder(@PathVariable  Integer id, @RequestBody OrderDTO orderDTO)
	{

			Order response=	orderService.updateOrders(id, orderDTO);
			return  ResponseEntity.ok(response);
	}

	@DeleteMapping("delete/{id}")
	ResponseEntity<?> deleteOrder() {
		return null;
	}

}
