package giuliaciampa.U5_W1_D5_Project.repositories;

import giuliaciampa.U5_W1_D5_Project.entities.Postazione;
import giuliaciampa.U5_W1_D5_Project.entities.Prenotazione;
import giuliaciampa.U5_W1_D5_Project.entities.Utente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.UUID;

public interface PrenotazioneRepository extends JpaRepository<Prenotazione, UUID> {


    boolean existsByUtenteAndDataPrenotazione(Utente utente, LocalDate dataPrenotazione);

    boolean existsByPostazioneAndDataPrenotazione(Postazione postazione, LocalDate dataPrenotazione);
    
}
