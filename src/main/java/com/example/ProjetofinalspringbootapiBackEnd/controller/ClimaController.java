package com.example.ProjetofinalspringbootapiBackEnd.controller;

import com.example.ProjetofinalspringbootapiBackEnd.model.Clima;
import com.example.ProjetofinalspringbootapiBackEnd.repository.ClimaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clima")
@CrossOrigin(origins = "*")
public class ClimaController {

    @Autowired
    private ClimaRepository climaRepository;

    // GET - Listar todos
    @GetMapping
    public List<Clima> listarTodos() {
        return climaRepository.findAll();
    }

    // POST - Cadastrar clima
    @PostMapping
    public Clima criar(@RequestBody Clima clima) {
        return climaRepository.save(clima);
    }

    // PUT - Atualizar clima
    @PutMapping("/{id}")
    public ResponseEntity<Clima> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Clima climaAtualizado) {

        Optional<Clima> climaExistente = climaRepository.findById(id);

        if (climaExistente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Clima clima = climaExistente.get();

        clima.setCidade(climaAtualizado.getCidade());
        clima.setPais(climaAtualizado.getPais());
        clima.setLatitude(climaAtualizado.getLatitude());
        clima.setLongitude(climaAtualizado.getLongitude());
        clima.setTemperatura(climaAtualizado.getTemperatura());
        clima.setVelocidadeVento(climaAtualizado.getVelocidadeVento());
        clima.setPrecipitacao(climaAtualizado.getPrecipitacao());

        Clima atualizado = climaRepository.save(clima);

        return ResponseEntity.ok(atualizado);
    }

    // DELETE - Excluir clima
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        if (!climaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        climaRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
