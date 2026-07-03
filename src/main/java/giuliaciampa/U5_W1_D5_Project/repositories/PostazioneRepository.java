package giuliaciampa.U5_W1_D5_Project.repositories;

import giuliaciampa.U5_W1_D5_Project.entities.Postazione;
import giuliaciampa.U5_W1_D5_Project.entities.TipoPostazione;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PostazioneRepository extends JpaRepository<Postazione, UUID> {
    boolean existsByCodiceUnivoco(long codiceUnivoco);

    List<Postazione> findByTipoAndEdificioCitta(TipoPostazione tipo, String citta);
}
