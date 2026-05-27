package com.example.javawebservice_ss12_b3.service;

import com.example.javawebservice_ss12_b3.model.Order;
import com.example.javawebservice_ss12_b3.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<Order> getAll() {
        return repository.findAll();
    }

    public Order getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order add(Order order) {
        return repository.save(order);
    }

    public Order update(Long id, Order newOrder) {
        Order o = getById(id);
        o.setCustomerName(newOrder.getCustomerName());
        o.setProduct(newOrder.getProduct());
        o.setQuantity(newOrder.getQuantity());
        o.setTotalAmount(newOrder.getTotalAmount());
        return repository.save(o);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}