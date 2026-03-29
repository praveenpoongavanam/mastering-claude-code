package com.example.petstore.service;

import com.example.petstore.model.Pet;
import com.example.petstore.repository.PetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PetService {

    private final PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    @Transactional(readOnly = true)
    public List<Pet> findAll() { return petRepository.findAll(); }

    @Transactional(readOnly = true)
    public Optional<Pet> findById(Long id) { return petRepository.findById(id); }

    @Transactional(readOnly = true)
    public List<Pet> findByStatus(String status) { return petRepository.findByStatus(status); }

    public Pet save(Pet pet) { return petRepository.save(pet); }

    public Optional<Pet> update(Long id, Pet updated) {
        return petRepository.findById(id).map(existing -> {
            existing.setName(updated.getName());
            existing.setSpecies(updated.getSpecies());
            existing.setStatus(updated.getStatus());
            existing.setPrice(updated.getPrice());
            return petRepository.save(existing);
        });
    }

    public boolean delete(Long id) {
        if (petRepository.existsById(id)) {
            petRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
