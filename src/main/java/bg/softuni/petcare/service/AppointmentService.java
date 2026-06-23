package bg.softuni.petcare.service;

import bg.softuni.petcare.model.binding.AppointmentAddBindingModel;
import bg.softuni.petcare.model.entity.Appointment;

import java.util.List;
import java.util.UUID;

public interface AppointmentService {

    boolean addAppointment(AppointmentAddBindingModel appointmentAddBindingModel);

    List<Appointment> getMyAppointments();

    void deleteAppointment(UUID id);
}