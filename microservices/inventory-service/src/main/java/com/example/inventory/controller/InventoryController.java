package com.example.inventory.controller;

import com.example.inventory.entity.InventoryItem;
import com.example.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService service;

    @GetMapping
    public List<InventoryItem> getAll() {
        return service.getAll();
    }

    @PostMapping("/{productId}")
    public InventoryItem updateStock(
            @PathVariable Long productId,
            @RequestParam Integer quantity) {

        return service.updateStock(productId, quantity);
    }
}
