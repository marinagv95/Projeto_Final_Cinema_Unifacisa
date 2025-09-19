package unifacisa.com.ProjetoCinema.services;

import org.springframework.stereotype.Service;
import unifacisa.com.ProjetoCinema.entities.Filme;
import unifacisa.com.ProjetoCinema.repositories.FilmeRepository;


import java.util.List;

@Service
public class FilmeService {

    private final FilmeRepository repository;


    public FilmeService(FilmeRepository repository) {
        this.repository = repository;
    }

    public List<Filme> listarTodos(){
        return repository.findAll();
    }

    public Filme salvar(Filme filme){
        return repository.save(filme);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }




}
