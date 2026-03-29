package com.example.petstore;

import com.example.petstore.model.Pet;
import com.example.petstore.repository.PetRepository;
import com.example.petstore.service.PetService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PetServiceTest {

    @Mock private PetRepository petRepository;
    @InjectMocks private PetService petService;

    @Test
    @DisplayName("findById returns pet when it exists")
    void findById_existingId_returnsPet() {
        Pet pet = new Pet("Buddy", "Dog", "available", 500.0);
        pet.setId(1L);
        when(petRepository.findById(1L)).thenReturn(Optional.of(pet));
        assertThat(petService.findById(1L)).isPresent();
    }

    @Test
    @DisplayName("findById returns empty for unknown ID")
    void findById_missingId_returnsEmpty() {
        when(petRepository.findById(99L)).thenReturn(Optional.empty());
        assertThat(petService.findById(99L)).isEmpty();
    }

    @Test
    @DisplayName("delete returns true when pet exists")
    void delete_existingPet_returnsTrue() {
        when(petRepository.existsById(1L)).thenReturn(true);
        assertThat(petService.delete(1L)).isTrue();
        verify(petRepository).deleteById(1L);
    }
}
