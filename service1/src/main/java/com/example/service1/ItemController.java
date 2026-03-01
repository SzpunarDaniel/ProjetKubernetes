package com.example.service1;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final ItemRepository repository;

    // Injection de dépendance via le constructeur
    public ItemController(ItemRepository repository) {
        this.repository = repository;
    }

    // GET /api/items → Liste tous les items
    @GetMapping
    public List<Item> getAll() {
        return repository.findAll();
    }

    // POST /api/items → Crée un nouvel item
    @PostMapping
    public ResponseEntity<Item> create(@RequestBody Item item) {
        Item saved = repository.save(item);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET /api/items/{id} → Récupère un item par son ID
    @GetMapping("/{id}")
    public ResponseEntity<Item> getById(@PathVariable Long id) {
        return repository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // PUT /api/items/{id} → Met à jour un item
    @PutMapping("/{id}")
    public ResponseEntity<Item> update(@PathVariable Long id, @RequestBody Item itemDetails) {
        return repository.findById(id)
            .map(item -> {
                item.setName(itemDetails.getName());
                item.setDescription(itemDetails.getDescription());
                Item updated = repository.save(item);
                return ResponseEntity.ok(updated);
            })
            .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/items/{id} → Supprime un item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}