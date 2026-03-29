package com.example.petstore;

import com.example.petstore.model.InventoryItem;
import com.example.petstore.repository.InventoryRepository;
import com.example.petstore.service.InventoryService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InventoryServiceTest {

    @Mock private InventoryRepository inventoryRepository;
    @InjectMocks private InventoryService inventoryService;

    @Test
    @DisplayName("findAll returns all inventory items")
    void findAll_returnsAllItems() {
        List<InventoryItem> items = List.of(
                new InventoryItem(1L, 10, "Aisle A"),
                new InventoryItem(2L, 5, "Aisle B")
        );
        when(inventoryRepository.findAll()).thenReturn(items);
        assertThat(inventoryService.findAll()).hasSize(2);
    }

    @Test
    @DisplayName("findById returns item when it exists")
    void findById_existingId_returnsItem() {
        InventoryItem item = new InventoryItem(1L, 10, "Aisle A");
        item.setId(1L);
        when(inventoryRepository.findById(1L)).thenReturn(Optional.of(item));
        assertThat(inventoryService.findById(1L)).isPresent();
    }

    @Test
    @DisplayName("findById returns empty for unknown ID")
    void findById_missingId_returnsEmpty() {
        when(inventoryRepository.findById(99L)).thenReturn(Optional.empty());
        assertThat(inventoryService.findById(99L)).isEmpty();
    }

    @Test
    @DisplayName("save delegates to repository and returns saved item")
    void save_item_delegatesToRepository() {
        InventoryItem item = new InventoryItem(1L, 10, "Aisle A");
        when(inventoryRepository.save(item)).thenReturn(item);
        assertThat(inventoryService.save(item)).isEqualTo(item);
        verify(inventoryRepository).save(item);
    }

    @Test
    @DisplayName("update returns updated item when ID exists")
    void update_existingId_updatesFields() {
        InventoryItem existing = new InventoryItem(1L, 10, "Aisle A");
        existing.setId(1L);
        InventoryItem updated = new InventoryItem(2L, 20, "Aisle B");
        when(inventoryRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(inventoryRepository.save(existing)).thenReturn(existing);

        Optional<InventoryItem> result = inventoryService.update(1L, updated);

        assertThat(result).isPresent();
        assertThat(existing.getPetId()).isEqualTo(2L);
        assertThat(existing.getQuantity()).isEqualTo(20);
        assertThat(existing.getLocation()).isEqualTo("Aisle B");
    }

    @Test
    @DisplayName("update returns empty when ID does not exist")
    void update_missingId_returnsEmpty() {
        when(inventoryRepository.findById(99L)).thenReturn(Optional.empty());
        assertThat(inventoryService.update(99L, new InventoryItem(1L, 5, "Aisle C"))).isEmpty();
        verify(inventoryRepository, never()).save(any());
    }

    @Test
    @DisplayName("delete returns true and removes item when ID exists")
    void delete_existingItem_returnsTrue() {
        when(inventoryRepository.existsById(1L)).thenReturn(true);
        assertThat(inventoryService.delete(1L)).isTrue();
        verify(inventoryRepository).deleteById(1L);
    }

    @Test
    @DisplayName("delete returns false without touching repository when ID is missing")
    void delete_missingItem_returnsFalse() {
        when(inventoryRepository.existsById(99L)).thenReturn(false);
        assertThat(inventoryService.delete(99L)).isFalse();
        verify(inventoryRepository, never()).deleteById(any());
    }
}
