package giuliaciampa.U5_W1_D5_Project.services;

import giuliaciampa.U5_W1_D5_Project.entities.Prenotazione;
import giuliaciampa.U5_W1_D5_Project.entities.StatoPostazione;
import giuliaciampa.U5_W1_D5_Project.exceptions.BusyStationException;
import giuliaciampa.U5_W1_D5_Project.exceptions.DuplicateReservationDateForUserException;
import giuliaciampa.U5_W1_D5_Project.repositories.PrenotazioneRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PrenotazioneService {
    //ATTRIBUTO
    private final PrenotazioneRepository prenotazioneRepository;

    //COSTRUTTORE
    public PrenotazioneService(PrenotazioneRepository prenotazioneRepository) {
        this.prenotazioneRepository = prenotazioneRepository;
    }

    //METODO SAVE
    public Prenotazione saveNewPrenotazione(Prenotazione newPrenotazione) {
        if (this.prenotazioneRepository.existsByUtenteAndDataPrenotazione(newPrenotazione.getUtente(), newPrenotazione.getDataPrenotazione())) {
            throw new DuplicateReservationDateForUserException(newPrenotazione.getDataPrenotazione(), newPrenotazione.getUtente());
        }

        if (this.prenotazioneRepository.existsByPostazioneAndDataPrenotazione(newPrenotazione.getPostazione(), newPrenotazione.getDataPrenotazione())) {
            throw new BusyStationException(newPrenotazione.getDataPrenotazione(), newPrenotazione.getPostazione().getCodiceUnivoco(), StatoPostazione.OCCUPATA);
        }

        newPrenotazione.setStatoPostazione(StatoPostazione.OCCUPATA);

        Prenotazione prenotazioneSalvata = this.prenotazioneRepository.save(newPrenotazione);

        log.info("prenotazione salvata con successo per l'utente " + prenotazioneSalvata.getUtente().getNomeCompleto() + " per la data " + prenotazioneSalvata.getDataPrenotazione());

        return prenotazioneSalvata;
    }

}
