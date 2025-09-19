package unifacisa.com.ProjetoCinema.controllers;

import org.springframework.web.bind.annotation.*;
import unifacisa.com.ProjetoCinema.entities.Assento;
import unifacisa.com.ProjetoCinema.services.AssentoService;


import java.util.List;

@RestController
@RequestMapping("/assentos")
public class AssentoController {

    private final AssentoService service;


    public AssentoController(AssentoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Assento> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public Assento criar(@RequestBody Assento assento) {
        return service.salvar(assento);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
