package com.mateus.tarefas_api.controller;

import com.mateus.tarefas_api.model.Tarefa;
import com.mateus.tarefas_api.repository.TarefaRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
@CrossOrigin(origins = "*")
public class TarefaController {

    private final TarefaRepository repo;

    public TarefaController(TarefaRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Tarefa> criar(@Valid @RequestBody Tarefa tarefa, UriComponentsBuilder uriBuilder) {
        Tarefa salva = repo.save(tarefa);
        var uri = uriBuilder.path("/tarefas/{id}").buildAndExpand(salva.getId()).toUri();
        return ResponseEntity.created(uri).body(salva);
    }

    @GetMapping
    public List<Tarefa> listar() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> obter(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable Long id, @Valid @RequestBody Tarefa dados) {
        return repo.findById(id).map(t -> {
            t.setNome(dados.getNome());
            t.setDataEntrega(dados.getDataEntrega());
            t.setResponsavel(dados.getResponsavel());
            return ResponseEntity.ok(repo.save(t));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return ResponseEntity.<Void>noContent().build();
        }
        return ResponseEntity.<Void>notFound().build();
    }
}
