package bg.softuni.petcare.model.binding;

import bg.softuni.petcare.model.enums.PetType;
import jakarta.validation.constraints.*;

public class PetEditBindingModel {

    @NotBlank(message = "Pet name is required.")
    @Size(min = 2, max = 30, message = "Pet name must be between 2 and 30 characters.")
    private String name;

    @NotNull(message = "Pet type is required.")
    private PetType type;

    @NotNull(message = "Age is required.")
    @Min(value = 0, message = "Age cannot be negative.")
    @Max(value = 30, message = "Age cannot be more than 30.")
    private Integer age;

    @NotBlank(message = "Breed is required.")
    @Size(min = 2, max = 30, message = "Breed must be between 2 and 30 characters.")
    private String breed;

    public String getName() {
        return name;
    }

    public PetType getType() {
        return type;
    }

    public Integer getAge() {
        return age;
    }

    public String getBreed() {
        return breed;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(PetType type) {
        this.type = type;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }
}