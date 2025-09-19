package unifacisa.com.ProjetoCinema.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import unifacisa.com.ProjetoCinema.enums.TipoSala;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private int idade;

    @Column(unique = true)
    private String email;

    @OneToMany(mappedBy = "usuarios", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Bilhete> bilhetes = new ArrayList<>();



}
