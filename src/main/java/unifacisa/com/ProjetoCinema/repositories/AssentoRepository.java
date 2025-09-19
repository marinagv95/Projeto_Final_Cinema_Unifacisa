package unifacisa.com.ProjetoCinema.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import unifacisa.com.ProjetoCinema.entities.Assento;



@Repository
public interface AssentoRepository extends JpaRepository<Assento, Long> {
}
