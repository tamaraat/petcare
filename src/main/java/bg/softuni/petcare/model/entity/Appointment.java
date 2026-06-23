package bg.softuni.petcare.model.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "appointments")
public class Appointment {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private LocalDate appointmentDate;

    @Column(nullable = false)
    private String serviceType;

    @Column(nullable = false)
    private String notes;

    @ManyToOne
    private Pet pet;

    public UUID getId() {
        return id;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public String getServiceType() {
        return serviceType;
    }

    public String getNotes() {
        return notes;
    }

    public Pet getPet() {
        return pet;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }
}