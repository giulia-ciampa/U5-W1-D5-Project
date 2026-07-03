package giuliaciampa.U5_W1_D5_Project.exceptions;

import giuliaciampa.U5_W1_D5_Project.entities.StatoPostazione;

import java.time.LocalDate;

public class BusyStationException extends RuntimeException {
    public BusyStationException(LocalDate dataPrenotazione, long codiceUnivoco, StatoPostazione statoPostazione) {
        super("impossibile completare la prenotazione per il giorno " + dataPrenotazione + " la postazione numero " + codiceUnivoco + " risulta " + statoPostazione);
    }
}
