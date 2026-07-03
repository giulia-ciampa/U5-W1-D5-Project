package giuliaciampa.U5_W1_D5_Project.runners;

import giuliaciampa.U5_W1_D5_Project.entities.*;
import giuliaciampa.U5_W1_D5_Project.exceptions.BusyStationException;
import giuliaciampa.U5_W1_D5_Project.exceptions.DuplicateException;
import giuliaciampa.U5_W1_D5_Project.exceptions.DuplicateReservationDateForUserException;
import giuliaciampa.U5_W1_D5_Project.exceptions.NotFoundException;
import giuliaciampa.U5_W1_D5_Project.services.EdificioService;
import giuliaciampa.U5_W1_D5_Project.services.PostazioneService;
import giuliaciampa.U5_W1_D5_Project.services.PrenotazioneService;
import giuliaciampa.U5_W1_D5_Project.services.UtenteService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class GestionePrenotazioniRunner implements CommandLineRunner {

    private final EdificioService edificioService;
    private final PostazioneService postazioneService;
    private final PrenotazioneService prenotazioneService;
    private final UtenteService utenteService;

    public GestionePrenotazioniRunner(EdificioService edificioService, PostazioneService postazioneService, PrenotazioneService prenotazioneService, UtenteService utenteService) {
        this.edificioService = edificioService;
        this.postazioneService = postazioneService;
        this.prenotazioneService = prenotazioneService;
        this.utenteService = utenteService;
    }

    @Override
    public void run(String... args) throws Exception {

        //SALVATAGGIO EDIFICI
        Edificio ed1 = new Edificio("Edificio A Università Sapienza", "Piazzale Aldo Moro, 5", "Roma");
        Edificio ed2 = new Edificio("Edificio B Università Sapienza", "Piazzale Aldo Moro, 5", "Roma");

        Edificio ed3 = new Edificio("Edificio A Università Sapienza", "Piazzale Aldo Moro, 5", "Roma");

        Edificio ed4 = new Edificio("Edificio A Università Bocconi", "Via Roberto Sarfatti, 25", "Milano");
        Edificio ed5 = new Edificio("Edificio B Università Bocconi", "Via Roberto Sarfatti, 25", "Milano");


        this.edificioService.saveNewEdificio(ed1);
        this.edificioService.saveNewEdificio(ed2);
        this.edificioService.saveNewEdificio(ed4);
        this.edificioService.saveNewEdificio(ed5);

        try {
            this.edificioService.saveNewEdificio(ed3); //eccezione funziona
        } catch (DuplicateException e) {
            System.out.println(e.getMessage());
        }

        //SALVATAGGIO POSTAZIONI

        //edificio recuperato


        Edificio ed1DalDB = this.edificioService.findById(ed5.getIdEdificio());
        Edificio ed2DalDB = this.edificioService.findById(ed2.getIdEdificio());
        Edificio ed4DalDB = this.edificioService.findById(ed4.getIdEdificio());

        Postazione postazione1 = new Postazione(4560321, "sedie e poltrone", TipoPostazione.OPENSPACE, 10, ed1DalDB);
        Postazione postazione2 = new Postazione(345678, "tavolo rifornito di penne e fogli", TipoPostazione.SALA_RIUNIONI, 20, ed1DalDB);
        Postazione postazione3 = new Postazione(342689, "stanza singola, una sola postazione", TipoPostazione.PRIVATO, 1, ed2DalDB);
        Postazione postazione4 = new Postazione(45612, "postazione doppia", TipoPostazione.PRIVATO, 2, ed4DalDB);
        Postazione postazione5 = new Postazione(32145, "postazione dotata di condizionatore", TipoPostazione.OPENSPACE, 5, ed4DalDB);

        this.postazioneService.saveNewPostazione(postazione1);
        this.postazioneService.saveNewPostazione(postazione2);
        this.postazioneService.saveNewPostazione(postazione3);
        this.postazioneService.saveNewPostazione(postazione4);
        this.postazioneService.saveNewPostazione(postazione5);


        //SALVATAGGIO UTENTI
        Utente utente1 = new Utente("CMPGLI", "Giulia Ciampa", "giulia.ciampa@fjs.com");
        Utente utente2 = new Utente("CRSRNL", "Cristiano Ronaldo", "cist.ron@fjd.com");
        Utente utente3 = new Utente("TZNFRR", "Tiziano Ferro", "tzn.ferro@gmail.com");
        Utente utente4 = new Utente("CLDBGL", "Claudio Baglioni", "cld.baglioni@gmail.com");
        Utente utente5 = new Utente("CLDBGL", "Rino Gaetano", "rino@gmail.com"); //test eccezione stesso username
        Utente utente6 = new Utente("ALSDLP", "Alessandro Del Piero", "cld.baglioni@gmail.com"); //test eccezione stessa email

        this.utenteService.saveNewUtente(utente1);
        this.utenteService.saveNewUtente(utente2);
        this.utenteService.saveNewUtente(utente3);
        this.utenteService.saveNewUtente(utente4);

        try {
            this.utenteService.saveNewUtente(utente5); //eccezione funziona
        } catch (DuplicateException e) {
            System.out.println(e.getMessage());
        }

        try {
            this.utenteService.saveNewUtente(utente6);
        } catch (DuplicateException e) {
            System.out.println(e.getMessage());
        }


//        //SALVATAGGIO PRENOTAZIONI
//        //postazioni trovate

        Postazione postazione1DalDB = this.postazioneService.findById(postazione1.getIdPostazione());
        Postazione postazione2DalDB = this.postazioneService.findById(postazione2.getIdPostazione());
        Postazione postazione3DalDB = this.postazioneService.findById(postazione3.getIdPostazione());
        Postazione postazione4DalDB = this.postazioneService.findById(postazione4.getIdPostazione());

        //utenti trovati
        Utente utente1dalDB = this.utenteService.findById(utente1.getIdUtente());
        Utente utente2dalDB = this.utenteService.findById(utente2.getIdUtente());
        Utente utente3dalDB = this.utenteService.findById(utente3.getIdUtente());
        Utente utente4dalDB = this.utenteService.findById(utente4.getIdUtente());

        Prenotazione prenotazione1 = new Prenotazione(LocalDate.of(2026, 7, 1), postazione1DalDB, utente1dalDB);
        Prenotazione prenotazione2 = new Prenotazione(LocalDate.of(2026, 7, 10), postazione1DalDB, utente1dalDB);
        Prenotazione prenotazione3 = new Prenotazione(LocalDate.of(2026, 7, 10), postazione2DalDB, utente1dalDB); //eccezione
        Prenotazione prenotazione4 = new Prenotazione(LocalDate.of(2026, 7, 1), postazione1DalDB, utente3dalDB); //eccezione


        this.prenotazioneService.saveNewPrenotazione(prenotazione1);
        this.prenotazioneService.saveNewPrenotazione(prenotazione2);


        try {
            this.prenotazioneService.saveNewPrenotazione(prenotazione3);
        } catch (DuplicateReservationDateForUserException e) {
            System.out.println(e.getMessage());
        }

        try {
            this.prenotazioneService.saveNewPrenotazione(prenotazione4);
        } catch (BusyStationException e) {
            System.out.println(e.getMessage());
        }

        //RICERCA PRENOTAZIONI TRAMITE CITTA' E TIPO
        System.out.println("TEST RICERCA POSTAZIONI");
        try {
            List<Postazione> postazioniTrovate = postazioneService.cercaPostazioni(TipoPostazione.PRIVATO, "Roma");
        } catch (NotFoundException e) {
            System.out.println(e.getMessage());
        }

    }

}


