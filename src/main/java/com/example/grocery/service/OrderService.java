package com.example.grocery.service;

import com.example.grocery.exception.ResourceNotFoundException;
import com.example.grocery.model.GroceryItem;
import com.example.grocery.model.Order;
import com.example.grocery.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private GroceryItemService groceryItemService;

    public Order create(Order order) {
        // Fetch items from DB to ensure they exist and have correct prices
        List<GroceryItem> items = order.getItems().stream()
                .map(item -> groceryItemService.getById(item.getId()))
                .toList();
        
        double total = items.stream()
                .mapToDouble(GroceryItem::getPrice)
                .sum();

        order.setItems(items);
        order.setTotalPrice(total);
        order.setOrderDate(LocalDate.now());
        return orderRepository.save(order);
    }

    public Order getById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    public List<Order> getAll() {
        return orderRepository.findAll();
    }

    public void delete(Long id) {
        orderRepository.deleteById(id);
    }
}
