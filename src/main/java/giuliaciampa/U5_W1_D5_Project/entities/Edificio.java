package giuliaciampa.U5_W1_D5_Project.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "edifici")
@NoArgsConstructor
@Getter
public class Edificio {
    //ATTRIBUTI

    @Id
    @GeneratedValue
    @Column(name = "id")
    private UUID idEdificio;

    @Column(name = "nome", nullable = false, length = 50)
    private String nomeEdificio;

    @Column(name = "indirizzo", nullable = false, length = 100)
    private String indirizzoEdificio;

    @Column(nullable = false, length = 30)
    private String citta;

    //COSTRUTTORE
    public Edificio(String nomeEdificio, String indirizzoEdificio, String citta) {
        this.nomeEdificio = nomeEdificio;
        this.indirizzoEdificio = indirizzoEdificio;
        this.citta = citta;
    }


    //TO STRING

    @Override
    public String toString() {
        return "Edificio{" +
                "idEdificio=" + getIdEdificio() +
                ", nomeEdificio='" + getNomeEdificio() + '\'' +
                ", indirizzoEdificio='" + getIndirizzoEdificio() + '\'' +
                ", citta='" + getCitta() + '\'' +
                '}';
    }
}
