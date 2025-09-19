package unifacisa.com.ProjetoCinema.services;

import org.springframework.stereotype.Service;
import unifacisa.com.ProjetoCinema.entities.Bilhete;
import unifacisa.com.ProjetoCinema.repositories.BilheteRepository;


import java.util.List;

@Service
public class BilheteService {

    private final BilheteRepository repository;


    public BilheteService(BilheteRepository repository) {
        this.repository = repository;
    }

    public List<Bilhete> listarTodos(){
        return repository.findAll();
    }

    public Bilhete salvar(Bilhete bilhete){
        return repository.save(bilhete);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }




}
