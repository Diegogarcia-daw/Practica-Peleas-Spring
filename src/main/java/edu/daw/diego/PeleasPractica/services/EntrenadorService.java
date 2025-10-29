package edu.daw.diego.PeleasPractica.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import edu.daw.diego.PeleasPractica.model.Entrenador;


import edu.daw.diego.PeleasPractica.repositories.IEntrenadorRepository;


@Service
public class EntrenadorService  implements IEntrenadorService{

    @Autowired
    private IEntrenadorRepository entrenadorRepository;

    @Override
    public List<Entrenador> ListarEntrenadores() {
        return entrenadorRepository.findAll();
    }

}
