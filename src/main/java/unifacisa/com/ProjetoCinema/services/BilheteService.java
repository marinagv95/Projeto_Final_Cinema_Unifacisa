package unifacisa.com.ProjetoCinema.services;

import org.springframework.stereotype.Service;
import unifacisa.com.ProjetoCinema.entities.Usuario;
import unifacisa.com.ProjetoCinema.repositories.UsuarioRepository;

import java.util.List;

@Service
public class BilheteService {

    private final UsuarioRepository repository;


    public BilheteService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Usuario> listarTodos(){
        return repository.findAll();
    }

    public Usuario salvar(Usuario usuario){
        return repository.save(usuario);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }




}
