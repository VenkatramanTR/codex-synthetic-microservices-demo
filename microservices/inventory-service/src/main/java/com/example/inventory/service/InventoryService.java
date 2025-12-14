package com.example.inventory.service;

import com.example.inventory.entity.InventoryItem;
import com.example.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository repository;

    public List<InventoryItem> getAll() {
        return repository.findAll();
    }

    public InventoryItem updateStock(Long productId, Integer qty) {
        InventoryItem item = repository.findByProductId(productId);

        if (item == null) {
            item = InventoryItem.builder()
                    .productId(productId)
                    .quantity(qty)
                    .build();
        } else {
            item.setQuantity(qty);
        }

        return repository.save(item);
    }
}
