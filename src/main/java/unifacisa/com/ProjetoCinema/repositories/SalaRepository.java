package unifacisa.com.ProjetoCinema.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import unifacisa.com.ProjetoCinema.entities.Sala;

@Repository
public interface SalaRepository extends JpaRepository<Sala, Long> {
}
