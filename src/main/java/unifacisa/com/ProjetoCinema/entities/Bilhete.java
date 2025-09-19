package unifacisa.com.ProjetoCinema.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import unifacisa.com.ProjetoCinema.enums.TipoBilhete;

@Entity
@Table(name = "bilhetes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Bilhete {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

   
    private double preco;

    @Enumerated(EnumType.STRING)
    private TipoBilhete tipo;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuarios;

    @ManyToOne
    @JoinColumn(name = "filme_id")
    @JsonIgnore
    private Filme filmes;

    @OneToOne(mappedBy = "bilhete", cascade = CascadeType.ALL)
    @JsonIgnore
    private Assento assento;





}
