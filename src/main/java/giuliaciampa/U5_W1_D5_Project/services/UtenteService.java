package giuliaciampa.U5_W1_D5_Project.services;

import giuliaciampa.U5_W1_D5_Project.entities.Utente;
import giuliaciampa.U5_W1_D5_Project.exceptions.DuplicateException;
import giuliaciampa.U5_W1_D5_Project.exceptions.NotFoundException;
import giuliaciampa.U5_W1_D5_Project.repositories.UtenteRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class UtenteService {
    //ATTRIBUTO
    private final UtenteRepository utenteRepository;

    //COSTRUTORE
    public UtenteService(UtenteRepository utenteRepository) {
        this.utenteRepository = utenteRepository;
    }

    //METODO SAVE
    public Utente saveNewUtente(Utente newUtente) {
        if (this.utenteRepository.existsByUsername(newUtente.getUsername())) {
            throw new DuplicateException("l'utente con username " + newUtente.getUsername() + " esiste già");
        }

        if (this.utenteRepository.existsByEmail(newUtente.getEmail())) {
            throw new DuplicateException("l'utente con l'email " + newUtente.getEmail() + " esiste già");
        }

        Utente utenteSalvato = this.utenteRepository.save(newUtente);
        log.info("l'utente " + utenteSalvato.getUsername() + " è stato salvato correttamente");
        return utenteSalvato;
    }

    //METODO FIND BY ID
    public Utente findById(UUID id) {
        Utente utenteTrovato = this.utenteRepository.findById(id).orElseThrow(() -> new NotFoundException("l'utente con id " + id + " non è stato trovato"));
        return utenteTrovato;
    }
    
}
