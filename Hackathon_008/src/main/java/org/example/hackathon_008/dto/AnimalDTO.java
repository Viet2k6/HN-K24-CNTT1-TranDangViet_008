package org.example.hackathon_008.dto;

import jakarta.validation.constraints.*;
import org.springframework.web.multipart.MultipartFile;

public class AnimalDTO {
    private Long id;

    @NotBlank(message = "Tên không được để trống")
    @Size(min = 5, max = 150, message = "Tên phải dài từ 5-150 ký tự")
    private String name;

    @NotBlank(message = "Chủng loài không đươc để trống")
    private String species;

    @NotNull(message = "Tuổi không được để trống")
    @Min(value = 0, message= "Tuổi phải lớn hơn hoặc bằng 0")
    private Integer age;

    private String animalImage;

    private MultipartFile file;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getAnimalImage() {
        return animalImage;
    }

    public void setAnimalImage(String animalImage) {
        this.animalImage = animalImage;
    }

    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }
}
