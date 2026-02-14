package com.example.grocery.controller;

import com.example.grocery.model.GroceryItem;
import com.example.grocery.service.GroceryItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/items")
public class GroceryItemController {

    @Autowired
    private GroceryItemService service;

    @PostMapping
    public GroceryItem create(@RequestBody GroceryItem item) {
        return service.create(item);
    }

    @GetMapping("/{id}")
    public GroceryItem get(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<GroceryItem> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public GroceryItem update(@PathVariable Long id, @RequestBody GroceryItem item) {
        return service.update(id, item);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
