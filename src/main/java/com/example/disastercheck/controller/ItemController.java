package com.example.disastercheck.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.disastercheck.service.ItemService;

@RestController
@RequestMapping("/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public List<String> getItems() {
        return itemService.getItems();
    }
}
