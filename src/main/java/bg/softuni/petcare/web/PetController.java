package bg.softuni.petcare.web;

import bg.softuni.petcare.model.binding.PetAddBindingModel;
import bg.softuni.petcare.model.binding.PetEditBindingModel;
import bg.softuni.petcare.model.enums.PetType;
import bg.softuni.petcare.service.PetService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.UUID;

@Controller
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @ModelAttribute("petAddBindingModel")
    public PetAddBindingModel petAddBindingModel() {
        return new PetAddBindingModel();
    }

    @ModelAttribute("petTypes")
    public PetType[] petTypes() {
        return PetType.values();
    }

    @GetMapping("/pets/add")
    public String addPet() {
        return "pet-add";
    }

    @PostMapping("/pets/add")
    public String addPetConfirm(
            @Valid PetAddBindingModel petAddBindingModel,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("petAddBindingModel", petAddBindingModel);
            redirectAttributes.addFlashAttribute(
                    "org.springframework.validation.BindingResult.petAddBindingModel",
                    bindingResult);

            return "redirect:/pets/add";
        }

        boolean added = petService.addPet(petAddBindingModel);

        if (!added) {
            redirectAttributes.addFlashAttribute("petAddBindingModel", petAddBindingModel);
            redirectAttributes.addFlashAttribute("petError", true);

            return "redirect:/pets/add";
        }

        return "redirect:/my-pets";
    }

    @GetMapping("/my-pets")
    public String myPets(Model model) {
        model.addAttribute("pets", petService.getMyPets());
        return "my-pets";
    }

    @PostMapping("/pets/delete/{id}")
    public String deletePet(@PathVariable UUID id) {
        petService.deletePet(id);
        return "redirect:/my-pets";
    }

    @GetMapping("/pets/edit/{id}")
    public String editPet(@PathVariable UUID id, Model model) {
        PetEditBindingModel petEditBindingModel = petService.getPetForEdit(id);

        if (petEditBindingModel == null) {
            return "redirect:/my-pets";
        }

        model.addAttribute("petEditBindingModel", petEditBindingModel);
        model.addAttribute("petId", id);

        return "pet-edit";
    }

    @PostMapping("/pets/edit/{id}")
    public String editPetConfirm(
            @PathVariable UUID id,
            @Valid PetEditBindingModel petEditBindingModel,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("petEditBindingModel", petEditBindingModel);
            redirectAttributes.addFlashAttribute(
                    "org.springframework.validation.BindingResult.petEditBindingModel",
                    bindingResult);

            return "redirect:/pets/edit/" + id;
        }

        petService.editPet(id, petEditBindingModel);

        return "redirect:/my-pets";
    }
}