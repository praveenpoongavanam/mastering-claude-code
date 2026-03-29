package com.example.petstore.repository;

import com.example.petstore.model.Pet;
import org.springframework.data.jpa.domain.Specification;

public class PetSpecification {

    private PetSpecification() {}

    public static Specification<Pet> hasName(String name) {
        return (root, query, cb) ->
                name == null ? null : cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    public static Specification<Pet> hasStatus(String status) {
        return (root, query, cb) ->
                status == null ? null : cb.equal(root.get("status"), status);
    }

    public static Specification<Pet> hasCategory(String category) {
        return (root, query, cb) ->
                category == null ? null : cb.equal(root.get("category"), category);
    }
}
