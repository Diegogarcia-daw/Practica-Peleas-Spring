package edu.daw.diego.PeleasPractica.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.daw.diego.PeleasPractica.model.Estadio;
import edu.daw.diego.PeleasPractica.repositories.IEstadioRespository;

@Service
public class EstadioService implements IEstadioService {

    @Autowired
    private IEstadioRespository estadioRepository;

    @Override
    public List<Estadio> ListarEstadios() {
        return estadioRepository.findAll();
    }

}
