package bg.softuni.petcare.service.impl;

import bg.softuni.petcare.model.binding.PetAddBindingModel;
import bg.softuni.petcare.model.binding.PetEditBindingModel;
import bg.softuni.petcare.model.entity.Pet;
import bg.softuni.petcare.model.entity.User;
import bg.softuni.petcare.repository.PetRepository;
import bg.softuni.petcare.repository.UserRepository;
import bg.softuni.petcare.service.PetService;
import bg.softuni.petcare.user.CurrentUser;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PetServiceImpl implements PetService {

    private final PetRepository petRepository;
    private final UserRepository userRepository;
    private final CurrentUser currentUser;

    public PetServiceImpl(PetRepository petRepository,
                          UserRepository userRepository,
                          CurrentUser currentUser) {
        this.petRepository = petRepository;
        this.userRepository = userRepository;
        this.currentUser = currentUser;
    }

    @Override
    public boolean addPet(PetAddBindingModel petAddBindingModel) {
        if (!currentUser.isLoggedIn()) {
            return false;
        }

        User owner = userRepository.findById(currentUser.getId()).orElse(null);

        if (owner == null) {
            return false;
        }

        Pet pet = new Pet();
        pet.setName(petAddBindingModel.getName());
        pet.setType(petAddBindingModel.getType());
        pet.setAge(petAddBindingModel.getAge());
        pet.setBreed(petAddBindingModel.getBreed());
        pet.setOwner(owner);

        petRepository.save(pet);

        return true;
    }

    @Override
    public List<Pet> getMyPets() {
        if (!currentUser.isLoggedIn()) {
            return List.of();
        }

        User owner = userRepository.findById(currentUser.getId()).orElse(null);

        if (owner == null) {
            return List.of();
        }

        return petRepository.findAllByOwner(owner);
    }

    @Override
    public void deletePet(UUID id) {
        Pet pet = petRepository.findById(id).orElse(null);

        if (pet == null || pet.getOwner() == null) {
            return;
        }

        if (!pet.getOwner().getId().equals(currentUser.getId())) {
            return;
        }

        petRepository.delete(pet);
    }

    @Override
    public PetEditBindingModel getPetForEdit(UUID id) {
        Pet pet = petRepository.findById(id).orElse(null);

        if (pet == null || pet.getOwner() == null) {
            return null;
        }

        if (!pet.getOwner().getId().equals(currentUser.getId())) {
            return null;
        }

        PetEditBindingModel model = new PetEditBindingModel();
        model.setName(pet.getName());
        model.setType(pet.getType());
        model.setAge(pet.getAge());
        model.setBreed(pet.getBreed());

        return model;
    }

    @Override
    public boolean editPet(UUID id, PetEditBindingModel petEditBindingModel) {
        Pet pet = petRepository.findById(id).orElse(null);

        if (pet == null || pet.getOwner() == null) {
            return false;
        }

        if (!pet.getOwner().getId().equals(currentUser.getId())) {
            return false;
        }

        pet.setName(petEditBindingModel.getName());
        pet.setType(petEditBindingModel.getType());
        pet.setAge(petEditBindingModel.getAge());
        pet.setBreed(petEditBindingModel.getBreed());

        petRepository.save(pet);

        return true;
    }
}