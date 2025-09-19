package unifacisa.com.ProjetoCinema.controllers;

import org.springframework.web.bind.annotation.*;
import unifacisa.com.ProjetoCinema.entities.Usuario;
import unifacisa.com.ProjetoCinema.services.UsuarioService;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class BilheteController {

    private final UsuarioService service;


    public BilheteController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<Usuario> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public Usuario criar(@RequestBody Usuario usuario) {
        return service.salvar(usuario);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
