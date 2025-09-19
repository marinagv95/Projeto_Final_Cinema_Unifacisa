package unifacisa.com.ProjetoCinema.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import unifacisa.com.ProjetoCinema.entities.Usuario;

@Repository
public interface BilheteRepository extends JpaRepository<Usuario, Long> {
}
