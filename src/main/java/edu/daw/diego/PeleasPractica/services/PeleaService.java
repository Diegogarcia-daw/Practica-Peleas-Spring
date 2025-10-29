package edu.daw.diego.PeleasPractica.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.daw.diego.PeleasPractica.repositories.IPeleaRespository;


@Service
public class PeleaService implements IPeleaService {

    @Autowired
    private IPeleaRespository peleaRepository;

}
