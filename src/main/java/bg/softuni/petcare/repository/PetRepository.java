package bg.softuni.petcare.repository;

import bg.softuni.petcare.model.entity.Pet;
import bg.softuni.petcare.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PetRepository extends JpaRepository<Pet, UUID> {

    List<Pet> findAllByOwner(User owner);
}