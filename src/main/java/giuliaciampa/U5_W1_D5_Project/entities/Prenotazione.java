package giuliaciampa.U5_W1_D5_Project.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;


@Entity
@Table(name = "prenotazioni")
@NoArgsConstructor
@Getter
public class Prenotazione {

    //ATTRIBUTI

    @Id
    @GeneratedValue
    @Column(name = "id")
    private UUID idPrenotazione;

    @Column(name = "data", nullable = false)
    private LocalDate dataPrenotazione;

    @JoinColumn(nullable = false)
    @ManyToOne
    private Postazione postazione;


    @JoinColumn(nullable = false)
    @ManyToOne
    private Utente utente;

    @Column(name = "stato", nullable = false)
    @Enumerated(EnumType.STRING)
    @Setter
    private StatoPostazione statoPostazione;

    //COSTRUTTORE

    public Prenotazione(LocalDate dataPrenotazione, Postazione postazione, Utente utente, StatoPostazione statoPostazione) {
        this.dataPrenotazione = dataPrenotazione;
        this.postazione = postazione;
        this.utente = utente;
        this.statoPostazione = statoPostazione;
    }

    //TOSTRING


    @Override
    public String toString() {
        return "Prenotazione{" +
                "idPrenotazione=" + idPrenotazione +
                ", giornoPrenotazione=" + dataPrenotazione +
                ", postazione=" + postazione +
                ", utente=" + utente +
                ", statoPostazione=" + statoPostazione +
                '}';
    }
}
