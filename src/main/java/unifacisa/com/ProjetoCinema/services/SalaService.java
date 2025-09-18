package unifacisa.com.ProjetoCinema.services;

import org.springframework.stereotype.Service;
import unifacisa.com.ProjetoCinema.entities.Sala;
import unifacisa.com.ProjetoCinema.repositories.SalaRepository;

import java.util.List;

@Service
public class SalaService {

    private final SalaRepository repository;


    public SalaService(SalaRepository repository) {
        this.repository = repository;
    }

    public List<Sala> listarTodos(){
        return repository.findAll();
    }

    public Sala salvar(Sala sala){
        return repository.save(sala);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }




}
