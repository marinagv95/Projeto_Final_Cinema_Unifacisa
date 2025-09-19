package unifacisa.com.ProjetoCinema.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "filmes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Filme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private int duracao;
    private int classificacao;
    private String genero;

    @ManyToMany(mappedBy = "filmes")
    @JsonIgnore
    private List<Sala> salas = new ArrayList<>();

    @OneToMany(mappedBy = "filmes", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Bilhete> bilhetes = new ArrayList<>();

}
