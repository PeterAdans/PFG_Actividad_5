package micoservicio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import micoservicio.modelo.entities.Comercial;

public interface ComercialRepository extends JpaRepository<Comercial, Integer> {

}
