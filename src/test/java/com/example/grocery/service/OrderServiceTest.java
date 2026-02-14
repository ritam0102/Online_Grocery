package com.example.grocery.service;

import com.example.grocery.model.GroceryItem;
import com.example.grocery.model.Order;
import com.example.grocery.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private GroceryItemService groceryItemService;

    @InjectMocks
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateOrderCalculatesTotalPrice() {
        // Arrange
        GroceryItem item1 = new GroceryItem();
        item1.setId(1L);
        item1.setPrice(10.0);

        GroceryItem item2 = new GroceryItem();
        item2.setId(2L);
        item2.setPrice(20.0);

        Order order = new Order();
        order.setItems(Arrays.asList(item1, item2));

        when(groceryItemService.getById(1L)).thenReturn(item1);
        when(groceryItemService.getById(2L)).thenReturn(item2);
        when(orderRepository.save(any(Order.class))).thenAnswer(i -> i.getArguments()[0]);

        // Act
        Order createdOrder = orderService.create(order);

        // Assert
        assertEquals(30.0, createdOrder.getTotalPrice());
        verify(groceryItemService, times(1)).getById(1L);
        verify(groceryItemService, times(1)).getById(2L);
        verify(orderRepository, times(1)).save(order);
    }
}
