package giuliaciampa.U5_W1_D5_Project.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@NoArgsConstructor
@Table(name = "utenti")
@Getter

public class Utente {

    //ATTRIBUTI
    @Id
    @GeneratedValue
    @Column(name = "id")
    private UUID idUtente;

    @Column(nullable = false, unique = true, length = 20)
    private String username;

    @Column(name = "nome_completo", length = 40)
    private String nomeCompleto;

    @Column(unique = true, nullable = false, length = 60)
    private String email;

    //COSTRUTTORE
    public Utente(String username, String nomeCompleto, String email) {
        this.username = username;
        this.nomeCompleto = nomeCompleto;
        this.email = email;
    }

    //TOSTRING

    @Override
    public String toString() {
        return "Utente{" +
                "idUtente=" + getIdUtente() +
                ", username='" + getUsername() + '\'' +
                ", nomeCompleto='" + getNomeCompleto() + '\'' +
                ", email='" + getEmail() + '\'' +
                '}';
    }
}
