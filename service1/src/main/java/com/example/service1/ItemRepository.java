package com.example.service1;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    // JpaRepository fournit automatiquement :
    // - findAll() : récupère tous les items
    // - findById(Long id) : récupère un item par son ID
    // - save(Item item) : crée ou met à jour un item
    // - deleteById(Long id) : supprime un item
}