package bg.softuni.petcare.service;

import bg.softuni.petcare.model.binding.PetAddBindingModel;
import bg.softuni.petcare.model.binding.PetEditBindingModel;
import bg.softuni.petcare.model.entity.Pet;

import java.util.List;
import java.util.UUID;

public interface PetService {

    boolean addPet(PetAddBindingModel petAddBindingModel);

    List<Pet> getMyPets();

    void deletePet(UUID id);

    PetEditBindingModel getPetForEdit(UUID id);

    boolean editPet(UUID id, PetEditBindingModel petEditBindingModel);
}