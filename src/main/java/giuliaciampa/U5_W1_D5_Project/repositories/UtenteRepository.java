package giuliaciampa.U5_W1_D5_Project.repositories;

import giuliaciampa.U5_W1_D5_Project.entities.Utente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UtenteRepository extends JpaRepository<Utente, UUID> {
    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
