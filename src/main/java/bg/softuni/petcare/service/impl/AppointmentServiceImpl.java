package bg.softuni.petcare.service.impl;

import bg.softuni.petcare.model.binding.AppointmentAddBindingModel;
import bg.softuni.petcare.model.entity.Appointment;
import bg.softuni.petcare.model.entity.Pet;
import bg.softuni.petcare.model.entity.User;
import bg.softuni.petcare.repository.AppointmentRepository;
import bg.softuni.petcare.repository.PetRepository;
import bg.softuni.petcare.repository.UserRepository;
import bg.softuni.petcare.service.AppointmentService;
import bg.softuni.petcare.user.CurrentUser;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PetRepository petRepository;
    private final UserRepository userRepository;
    private final CurrentUser currentUser;

    public AppointmentServiceImpl(AppointmentRepository appointmentRepository,
                                  PetRepository petRepository,
                                  UserRepository userRepository,
                                  CurrentUser currentUser) {
        this.appointmentRepository = appointmentRepository;
        this.petRepository = petRepository;
        this.userRepository = userRepository;
        this.currentUser = currentUser;
    }

    @Override
    public boolean addAppointment(AppointmentAddBindingModel model) {
        if (!currentUser.isLoggedIn()) {
            return false;
        }

        Pet pet = petRepository.findById(model.getPetId()).orElse(null);

        if (pet == null || pet.getOwner() == null) {
            return false;
        }

        if (!pet.getOwner().getId().equals(currentUser.getId())) {
            return false;
        }

        Appointment appointment = new Appointment();
        appointment.setPet(pet);
        appointment.setAppointmentDate(model.getAppointmentDate());
        appointment.setServiceType(model.getServiceType());
        appointment.setNotes(model.getNotes());

        appointmentRepository.save(appointment);

        return true;
    }

    @Override
    public List<Appointment> getMyAppointments() {
        if (!currentUser.isLoggedIn()) {
            return List.of();
        }

        User owner = userRepository.findById(currentUser.getId()).orElse(null);

        if (owner == null) {
            return List.of();
        }

        List<Pet> pets = petRepository.findAllByOwner(owner);

        if (pets.isEmpty()) {
            return List.of();
        }

        return appointmentRepository.findAllByPetIn(pets);
    }

    @Override
    public void deleteAppointment(UUID id) {
        Appointment appointment = appointmentRepository.findById(id).orElse(null);

        if (appointment == null || appointment.getPet() == null || appointment.getPet().getOwner() == null) {
            return;
        }

        if (!appointment.getPet().getOwner().getId().equals(currentUser.getId())) {
            return;
        }

        appointmentRepository.delete(appointment);
    }
}