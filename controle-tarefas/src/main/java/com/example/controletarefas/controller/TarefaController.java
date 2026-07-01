package com.example.controletarefas.controller;

import com.example.controletarefas.dto.TarefaDTO;
import com.example.controletarefas.model.Tarefa;
import com.example.controletarefas.service.TarefaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaService tarefaService;

    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody @Valid TarefaDTO dto) {
        Tarefa tarefa = tarefaService.cadastrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(tarefa);
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.status(HttpStatus.OK).body(tarefaService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        Optional<Tarefa> tarefa = tarefaService.buscarPorId(id);

        if (tarefa.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Tarefa nao encontrada");
        }

        return ResponseEntity.status(HttpStatus.OK).body(tarefa.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody @Valid TarefaDTO dto) {
        Optional<Tarefa> tarefa = tarefaService.atualizar(id, dto);

        if (tarefa.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Tarefa nao encontrada");
        }

        return ResponseEntity.status(HttpStatus.OK).body(tarefa.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> remover(@PathVariable Long id) {
        boolean removido = tarefaService.remover(id);

        if (!removido) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Tarefa nao encontrada");
        }

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}