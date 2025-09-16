package com.example.Estudante.Service;

import com.example.Estudante.Model.Estudante;
import com.example.Estudante.Repository.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudanteService {

    @Autowired
    private EstudanteRepository estudanteRepository;

    public List<Estudante> listarEstudantes(){
        return estudanteRepository.findAll();
    }

    public Estudante salvarEstudantes(Estudante estudante){
        return estudanteRepository.save(estudante);
    }

    public Optional<Estudante> buscarEstudante(Long id){
        return estudanteRepository.findById(id);
    }

    public void deletarEstudante(Long id){
        estudanteRepository.deleteById(id);
    }



}
