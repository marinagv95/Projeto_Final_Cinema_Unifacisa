package unifacisa.com.ProjetoCinema.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import unifacisa.com.ProjetoCinema.enums.TipoBilhete;

@Entity
@Table(name = "assentos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Assento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String codigo;
    private boolean status;


    @ManyToOne
    @JoinColumn(name = "sala_id")
    private Sala sala;
    
    @OneToOne
    @JoinColumn(name = "bilhete_id")
    private Bilhete bilhete;

}
