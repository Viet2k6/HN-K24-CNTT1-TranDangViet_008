package org.example.hackathon_008.controller;

import jakarta.validation.Valid;
import org.example.hackathon_008.model.Animal;
import org.example.hackathon_008.service.AnimalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.example.hackathon_008.dto.AnimalDTO;
import java.io.File;
import java.io.IOException;

@Controller
@RequestMapping("/animals")
public class AnimalController {
    @Autowired
    private AnimalService service;
    private final String UPLOAD_DIR = "C:\\Users\\ADMIN\\Downloads\\Hackathon_008\\src\\main\\webapp\\WEB-INF\\artImage";

    @GetMapping
    public String list(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        model.addAttribute("animals",
                keyword == null ? service.getAll() : service.search(keyword));
        model.addAttribute("keyword", keyword);
        return "animal-list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("animal", new AnimalDTO());
        return "animal-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("animal") AnimalDTO dto, BindingResult result) throws IOException {
        if (result.hasErrors()) {
            return "animal-form";
        }

        Animal animal = new Animal();
        animal.setId(dto.getId());
        animal.setName(dto.getName());
        animal.setSpecies(dto.getSpecies());
        animal.setAge(dto.getAge());
        animal.setAnimalImage(dto.getAnimalImage());
        MultipartFile file = dto.getFile();
        if (file != null && !file.isEmpty()) {
            File dir = new File(UPLOAD_DIR);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            String fileName = file.getOriginalFilename();
            File dest = new File(dir, fileName);
            file.transferTo(dest);
            animal.setAnimalImage(fileName);
        } else if (animal.getAnimalImage() == null || animal.getAnimalImage().isEmpty()) {
            animal.setAnimalImage("default.png");
        }

        service.save(animal);
        return "redirect:/animals";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        service.delete(id);
        return "redirect:/animals";
    }
}