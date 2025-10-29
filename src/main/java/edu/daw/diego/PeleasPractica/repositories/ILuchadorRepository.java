package edu.daw.diego.PeleasPractica.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.daw.diego.PeleasPractica.model.Luchador;

public interface ILuchadorRepository extends JpaRepository<Luchador, Long> {

}
