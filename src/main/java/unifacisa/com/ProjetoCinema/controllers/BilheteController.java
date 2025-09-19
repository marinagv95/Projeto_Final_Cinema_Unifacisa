package unifacisa.com.ProjetoCinema.controllers;

import org.springframework.web.bind.annotation.*;
import unifacisa.com.ProjetoCinema.entities.Bilhete;
import unifacisa.com.ProjetoCinema.services.BilheteService;


import java.util.List;

@RestController
@RequestMapping("/bilhetes")
public class BilheteController {

    private final BilheteService service;


    public BilheteController(BilheteService service) {
        this.service = service;
    }

    @GetMapping
    public List<Bilhete> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public Bilhete criar(@RequestBody Bilhete bilhete) {
        return service.salvar(bilhete);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
