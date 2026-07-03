package giuliaciampa.U5_W1_D5_Project.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "postazioni")
@NoArgsConstructor
@Getter
public class Postazione {
    //ATTRIBUTI

    @Id
    @GeneratedValue
    @Column(name = "id")
    private UUID idPostazione;

    @Column(name = "codice_univoco", nullable = false, unique = true)
    private long codiceUnivoco;

    @Column(length = 200)
    private String descrizione;

    @Enumerated(EnumType.STRING)
    @Setter
    @Column(name = "tipo", nullable = false)
    private TipoPostazione tipoPostazione;

    @Column(name = "numero_massimo_occupanti", nullable = false)
    private int numeroMassimoOccupanti;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Edificio edificio;

    //COSTRUTTORE

    public Postazione(long codiceUnivoco, String descrizione, TipoPostazione tipoPostazione, int numeroMassimoOccupanti, Edificio edificio) {
        this.codiceUnivoco = codiceUnivoco;
        this.descrizione = descrizione;
        this.tipoPostazione = tipoPostazione;
        this.numeroMassimoOccupanti = numeroMassimoOccupanti;
        this.edificio = edificio;

    }


    //TOSTRING

    @Override
    public String toString() {
        return "Postazione{" +
                "idPostazione=" + getIdPostazione() +
                ", codiceUnivoco=" + getCodiceUnivoco() +
                ", descrizione='" + getDescrizione() + '\'' +
                ", tipoPostazione=" + getTipoPostazione() +
                ", numeroMassimoOccupanti=" + getNumeroMassimoOccupanti() +
                ", edificio=" + getEdificio() +
                '}';
    }
}
