package com.example.Order.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Order.entity.OrderList;


public interface OrderListRepository extends JpaRepository<OrderList, Integer> {

}
