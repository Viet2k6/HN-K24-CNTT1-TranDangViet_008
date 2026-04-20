package org.example.hackathon_008.service;

import org.example.hackathon_008.model.Animal;
import org.example.hackathon_008.repository.AnimalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AnimalService {
    @Autowired
    private AnimalRepository repo;
    public List<Animal> getAll() {
        return repo.findAll();
    }
    public void save(Animal a) {
        repo.save(a);
    }

    public Animal findById(Long id) {
        return repo.findById(id);
    }

    public void delete(Long id) {
        repo.delete(id);
    }

    public List<Animal> search(String keyword) {
        return repo.search(keyword);
    }
}