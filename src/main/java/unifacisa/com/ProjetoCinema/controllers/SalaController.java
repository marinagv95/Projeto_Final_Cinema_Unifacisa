package unifacisa.com.ProjetoCinema.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import unifacisa.com.ProjetoCinema.entities.Sala;
import unifacisa.com.ProjetoCinema.services.SalaService;

import java.util.List;

@RestController
@RequestMapping("/salas")
public class SalaController {

    private final SalaService service;


    public SalaController(SalaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Sala> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public Sala criar(@RequestBody Sala sala){
        return service.salvar(sala);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
