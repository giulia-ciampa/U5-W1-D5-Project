package giuliaciampa.U5_W1_D5_Project.services;

import giuliaciampa.U5_W1_D5_Project.entities.Postazione;
import giuliaciampa.U5_W1_D5_Project.entities.TipoPostazione;
import giuliaciampa.U5_W1_D5_Project.exceptions.DuplicateException;
import giuliaciampa.U5_W1_D5_Project.exceptions.NotFoundException;
import giuliaciampa.U5_W1_D5_Project.repositories.PostazioneRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class PostazioneService {
    //ATTRIBUTO
    private final PostazioneRepository postazioneRepository;

    //COSTRUTTORE
    public PostazioneService(PostazioneRepository postazioneRepository) {
        this.postazioneRepository = postazioneRepository;
    }

    //METODO SAVE
    public Postazione saveNewPostazione(Postazione newPostazione) {
        if (this.postazioneRepository.existsByCodiceUnivoco(newPostazione.getCodiceUnivoco())) {
            throw new DuplicateException("la prenotazione con codice univoco " + newPostazione.getCodiceUnivoco() + " esiste già.");
        }

        Postazione postazioneSalvata = this.postazioneRepository.save(newPostazione);
        log.info("la postazione con codice univoco" + postazioneSalvata.getCodiceUnivoco() + " è stata salvata correttamente");

        return postazioneSalvata;
    }

    //METODO FIND BY ID
    public Postazione findById(UUID id) {
        Postazione postazioneTrovata = this.postazioneRepository.findById(id).orElseThrow(() -> new NotFoundException("la postazione con id " + id + " non è stata trovata"));
        return postazioneTrovata;
    }

    //METODO FIND BY TIPO POSTAZIONE E CITTA'
    public List<Postazione> cercaPostazioni(TipoPostazione tipo, String citta) {
        List<Postazione> listaTrovata = postazioneRepository.findByTipoAndEdificioCitta(tipo, citta);
        if (listaTrovata.isEmpty()) {
            throw new NotFoundException("la lista risulta vuota");
        }
        log.info("ecco la tua lista in base al " + tipo + "e alla città" + citta + ": " + listaTrovata);
        return listaTrovata;
    }
}
