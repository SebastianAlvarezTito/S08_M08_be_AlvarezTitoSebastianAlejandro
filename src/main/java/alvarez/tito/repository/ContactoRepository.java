package alvarez.tito.repository;

import alvarez.tito.model.Contacto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactoRepository extends JpaRepository<Contacto, Long> {
    // Aquí ya tenemos métodos como save(), findAll(), deleteById(), etc.
}