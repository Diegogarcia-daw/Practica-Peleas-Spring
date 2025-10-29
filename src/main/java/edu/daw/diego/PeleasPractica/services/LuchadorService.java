package edu.daw.diego.PeleasPractica.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.daw.diego.PeleasPractica.repositories.ILuchadorRepository;

@Service
public class LuchadorService implements ILuchadorService {

    @Autowired
    private ILuchadorRepository luchadorRepository;

}
