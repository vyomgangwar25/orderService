package com.example.Order.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class OrderDTO {
	String username;
	String phoneNo;
	String Address;
	 private List<OrderItemDTO> orderItems;
}
