package com.example.Estudante.Controller;

import com.example.Estudante.Model.Estudante;
import com.example.Estudante.Service.EstudanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/estudantes")
public class EstudanteController {

    private final EstudanteService estudanteService;

    @Autowired
    private EstudanteController (EstudanteService estudanteService){
        this.estudanteService = estudanteService;
    }

    @PostMapping
    public Estudante salvarEstudantes(@RequestBody Estudante estudante){
        return estudanteService.salvarEstudantes(estudante);
    }

    @GetMapping
    public List<Estudante> listarEstudantes(){
        return estudanteService.listarEstudantes();
    }

    @GetMapping("/{id}")
    public Optional<Estudante> buscarEstudante (@PathVariable Long id) {
        return estudanteService.buscarEstudante(id);
    }

    @DeleteMapping("/{id}")
    public void deletarEstudante (@PathVariable Long id) {
        estudanteService.deletarEstudante(id);
    }
}
