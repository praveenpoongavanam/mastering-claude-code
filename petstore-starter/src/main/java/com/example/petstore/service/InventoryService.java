package com.example.petstore.service;

import com.example.petstore.model.InventoryItem;
import com.example.petstore.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Transactional(readOnly = true)
    public List<InventoryItem> findAll() { return inventoryRepository.findAll(); }

    @Transactional(readOnly = true)
    public Optional<InventoryItem> findById(Long id) { return inventoryRepository.findById(id); }

    public InventoryItem save(InventoryItem item) { return inventoryRepository.save(item); }

    public Optional<InventoryItem> update(Long id, InventoryItem updated) {
        return inventoryRepository.findById(id).map(existing -> {
            existing.setPetId(updated.getPetId());
            existing.setQuantity(updated.getQuantity());
            existing.setLocation(updated.getLocation());
            return inventoryRepository.save(existing);
        });
    }

    public boolean delete(Long id) {
        if (inventoryRepository.existsById(id)) {
            inventoryRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
