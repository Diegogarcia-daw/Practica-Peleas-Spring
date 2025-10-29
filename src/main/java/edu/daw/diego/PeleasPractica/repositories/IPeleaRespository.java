package edu.daw.diego.PeleasPractica.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.daw.diego.PeleasPractica.model.Pelea;
@Repository
public interface IPeleaRespository extends JpaRepository<Pelea, Long> {

}
