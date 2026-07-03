package giuliaciampa.U5_W1_D5_Project.exceptions;

import giuliaciampa.U5_W1_D5_Project.entities.Utente;

import java.time.LocalDate;

public class DuplicateReservationDateForUserException extends RuntimeException {
    public DuplicateReservationDateForUserException(LocalDate data, Utente utente) {
        super("l'utente " + utente.getNomeCompleto() + " ha già prenotato per la data " + data);
    }
}
