package com.example.Order.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.Order.dto.OrderDTO;
import com.example.Order.dto.OrderItemDTO;
import com.example.Order.entity.Order;
import com.example.Order.entity.OrderList;
import com.example.Order.repository.OrderListRepository;
import com.example.Order.repository.OrderRepository;

@Service
public class OrderService {

	@Autowired
	private OrderRepository orderRepository;
	@Autowired
	private OrderListRepository orderListRepository;

	private List<String> errorList;

	public ResponseEntity<?> createOrders(OrderDTO orderDTO) {

		errorList = new ArrayList<>();

		if (orderDTO == null) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Order payload is missing");
		}

		if (!validateOrder(orderDTO)) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorList);
		}

		try {

			Order orderEntity = new Order();
			orderEntity.setUsername(orderDTO.getUsername());
			orderEntity.setPhoneNo(orderDTO.getPhoneNo());
			orderEntity.setAddress(orderDTO.getAddress());
			orderRepository.save(orderEntity);

			if (orderDTO.getOrderItems() != null) {
				for (OrderItemDTO itemDTO : orderDTO.getOrderItems()) {
					OrderList item = new OrderList();
					item.setSkuName(itemDTO.getSkuName());
					item.setQuantity(itemDTO.getQuantity());
					item.setOrder(orderEntity);
					orderListRepository.save(item);

				}
			}

			return new ResponseEntity<>("Order created successfully", HttpStatus.OK);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Error saving order: " + e.getMessage());
		}
	}

	public Order updateOrders(Integer Id,OrderDTO orderDTO)
	{
		Order order = orderRepository.findById(Id)
				.orElseThrow(() -> new RuntimeException("Order not found with id: " + Id));
		order.setAddress(orderDTO.getAddress());
		order.setUsername(orderDTO.getUsername());
		order.setPhoneNo(orderDTO.getPhoneNo());
		order.getOrderlist().clear();
		for (OrderItemDTO itemDTO : orderDTO.getOrderItems()) {

			OrderList item = new OrderList();
			item.setSkuName(itemDTO.getSkuName());
			item.setQuantity(itemDTO.getQuantity());
			item.setPrice(itemDTO.getPrice());
			item.setOrder(order);
			order.getOrderlist().add(item);
		}

		return orderRepository.save(order);

	}


	/**
	 * Validates OrderDTO
	 */
	private boolean validateOrder(OrderDTO orderDTO) {
		if (orderDTO.getUsername() == null || orderDTO.getUsername().isEmpty()) {
			errorList.add("Username cannot be null or empty");
		}
		if (orderDTO.getPhoneNo() == null || orderDTO.getPhoneNo().isEmpty()) {
			errorList.add("Phone number cannot be null or empty");
		}

		if (orderDTO.getOrderItems() == null || orderDTO.getOrderItems().isEmpty()) {
			errorList.add("Order must contain at least one item");
		} else {
			for (OrderItemDTO item : orderDTO.getOrderItems()) {
				if (item.getSkuName() == null || item.getSkuName().isEmpty()) {
					errorList.add("SKU name cannot be null or empty");
				}
				if (item.getQuantity() == null || item.getQuantity() <= 0) {
					errorList.add("Quantity must be greater than zero");
				}
			}
		}

		return errorList.isEmpty();
	}
}
