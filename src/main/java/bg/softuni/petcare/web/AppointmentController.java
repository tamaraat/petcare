package bg.softuni.petcare.web;

import bg.softuni.petcare.model.binding.AppointmentAddBindingModel;
import bg.softuni.petcare.service.AppointmentService;
import bg.softuni.petcare.service.PetService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.UUID;

@Controller
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final PetService petService;

    public AppointmentController(AppointmentService appointmentService,
                                 PetService petService) {
        this.appointmentService = appointmentService;
        this.petService = petService;
    }

    @ModelAttribute("appointmentAddBindingModel")
    public AppointmentAddBindingModel appointmentAddBindingModel() {
        return new AppointmentAddBindingModel();
    }

    @GetMapping("/appointments/add")
    public String addAppointment(Model model) {
        model.addAttribute("pets", petService.getMyPets());
        return "appointment-add";
    }

    @PostMapping("/appointments/add")
    public String addAppointmentConfirm(
            @Valid AppointmentAddBindingModel appointmentAddBindingModel,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("appointmentAddBindingModel", appointmentAddBindingModel);
            return "redirect:/appointments/add";
        }

        appointmentService.addAppointment(appointmentAddBindingModel);

        return "redirect:/my-appointments";
    }

    @GetMapping("/my-appointments")
    public String myAppointments(Model model) {
        model.addAttribute("appointments", appointmentService.getMyAppointments());
        return "my-appointments";
    }

    @PostMapping("/appointments/delete/{id}")
    public String deleteAppointment(@PathVariable UUID id) {
        appointmentService.deleteAppointment(id);
        return "redirect:/my-appointments";
    }
}