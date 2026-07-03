package giuliaciampa.U5_W1_D5_Project.services;

import giuliaciampa.U5_W1_D5_Project.entities.Edificio;
import giuliaciampa.U5_W1_D5_Project.exceptions.DuplicateException;
import giuliaciampa.U5_W1_D5_Project.exceptions.NotFoundException;
import giuliaciampa.U5_W1_D5_Project.repositories.EdificioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class EdificioService {
    //ATTRIBUTO
    private final EdificioRepository edificioRepository;

    //COSTRUTTORE
    public EdificioService(EdificioRepository edificioRepository) {
        this.edificioRepository = edificioRepository;
    }

    //METODO SAVE
    public Edificio saveNewEdificio(Edificio newEdificio) {
        if (this.edificioRepository.existsByNameAndIndirizzoEdificio(newEdificio.getName(), newEdificio.getIndirizzoEdificio())) {
            throw new DuplicateException("l'edificio con il nome " + newEdificio.getName() + "che si trova in " + newEdificio.getIndirizzoEdificio() + " esiste già");
        }

        Edificio edificioSalvato = this.edificioRepository.save(newEdificio);
        log.info("l'edificio " + edificioSalvato.getName() + " con id " + edificioSalvato.getIdEdificio() + " è stato salvato correttamente");
        return edificioSalvato;
    }

    //METODO FIND BY ID
    public Edificio findById(UUID id) {
        Edificio edificioTrovato = this.edificioRepository.findById(id).orElseThrow(() -> new NotFoundException("l'edificio con id " + id + " non è stato trovato"));
        return edificioTrovato;
    }
}
