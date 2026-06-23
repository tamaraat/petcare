package bg.softuni.petcare.repository;

import bg.softuni.petcare.model.entity.Appointment;
import bg.softuni.petcare.model.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {

    List<Appointment> findAllByPetIn(List<Pet> pets);
}