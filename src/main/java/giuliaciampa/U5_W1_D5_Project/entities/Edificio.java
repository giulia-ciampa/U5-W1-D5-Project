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
    private String name;

    @Column(name = "indirizzo", nullable = false, length = 100)
    private String indirizzoEdificio;

    @Column(nullable = false, length = 30)
    private String citta;

    //COSTRUTTORE
    public Edificio(String name, String indirizzoEdificio, String citta) {
        this.name = name;
        this.indirizzoEdificio = indirizzoEdificio;
        this.citta = citta;
    }


    //TO STRING

    @Override
    public String toString() {
        return "Edificio{" +
                "idEdificio=" + getIdEdificio() +
                ", nomeEdificio='" + getName() + '\'' +
                ", indirizzoEdificio='" + getIndirizzoEdificio() + '\'' +
                ", citta='" + getCitta() + '\'' +
                '}';
    }
}
