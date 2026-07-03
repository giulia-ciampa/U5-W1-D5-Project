package giuliaciampa.U5_W1_D5_Project.repositories;

import giuliaciampa.U5_W1_D5_Project.entities.Edificio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface EdificioRepository extends JpaRepository<Edificio, UUID> {

    boolean existsByNameAndIndirizzoEdificio(String name, String indirizzoEdificio);
}
