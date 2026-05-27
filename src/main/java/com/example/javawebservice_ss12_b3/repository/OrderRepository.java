package com.example.javawebservice_ss12_b3.repository;

import com.example.javawebservice_ss12_b3.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}