package unifacisa.com.ProjetoCinema.controllers;

import org.springframework.web.bind.annotation.*;
import unifacisa.com.ProjetoCinema.entities.Filme;
import unifacisa.com.ProjetoCinema.services.FilmeService;

import java.util.List;

@RestController
@RequestMapping("/filmes")
public class FilmeController {

    private final FilmeService service;


    public FilmeController(FilmeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Filme> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public Filme criar(@RequestBody Filme filme) {
        return service.salvar(filme);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
