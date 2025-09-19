package unifacisa.com.ProjetoCinema.services;

import org.springframework.stereotype.Service;
import unifacisa.com.ProjetoCinema.entities.Assento;
import unifacisa.com.ProjetoCinema.repositories.AssentoRepository;

import java.util.List;

@Service
public class AssentoService {

    private final AssentoRepository repository;


    public AssentoService(AssentoRepository repository) {
        this.repository = repository;
    }

    public List<Assento> listarTodos(){
        return repository.findAll();
    }

    public Assento salvar(Assento assento){
        return repository.save(assento);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }




}
