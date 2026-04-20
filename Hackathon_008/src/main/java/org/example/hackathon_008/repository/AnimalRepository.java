package org.example.hackathon_008.repository;

import org.example.hackathon_008.model.Animal;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class AnimalRepository {

    private final Map<Long, Animal> db = new HashMap<>();
    private Long idCounter = 1L;

    public List<Animal> findAll() {
        return new ArrayList<>(db.values());
    }

    public void save(Animal a) {
        if (a.getId() == null) {
            a.setId(idCounter++);
        }
        db.put(a.getId(), a);
    }

    public Animal findById(Long id) {
        return db.get(id);
    }

    public void delete(Long id) {
        db.remove(id);
    }

    public List<Animal> search(String keyword) {
        List<Animal> result = new ArrayList<>();
        for (Animal a : db.values()) {
            if (a.getName().toLowerCase().contains(keyword.toLowerCase()) ||
                    a.getSpecies().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(a);
            }
        }
        return result;
    }
}