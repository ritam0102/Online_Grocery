package com.example.grocery.service;

import com.example.grocery.exception.ResourceNotFoundException;
import com.example.grocery.model.GroceryItem;
import com.example.grocery.repository.GroceryItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroceryItemService {

    @Autowired
    private GroceryItemRepository groceryItemRepository;

    public GroceryItem create(GroceryItem item) {
        return groceryItemRepository.save(item);
    }

    public GroceryItem getById(Long id) {
        return groceryItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Grocery Item not found with id: " + id));
    }

    public List<GroceryItem> getAll() {
        return groceryItemRepository.findAll();
    }

    public GroceryItem update(Long id, GroceryItem itemDetails) {
        GroceryItem item = getById(id);
        item.setName(itemDetails.getName());
        item.setCategory(itemDetails.getCategory());
        item.setPrice(itemDetails.getPrice());
        item.setQuantity(itemDetails.getQuantity());
        return groceryItemRepository.save(item);
    }

    public void delete(Long id) {
        groceryItemRepository.deleteById(id);
    }
}
