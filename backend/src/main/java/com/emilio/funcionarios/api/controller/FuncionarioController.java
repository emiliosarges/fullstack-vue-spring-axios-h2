package com.emilio.funcionarios.api.controller;

import com.emilio.funcionarios.domain.dto.FuncionarioDTO;
import com.emilio.funcionarios.domain.service.FuncionarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * Camada: Controller (API REST).
 * Responsabilidade: receber requisições HTTP do frontend (via Axios) e retornar respostas HTTP.
 * Comunicação: O Controller conversa APENAS com o Service (não diretamente com DAO/Repository).
 */
@RestController
@RequestMapping("/api/funcionarios")
@CrossOrigin(origins = {"http://localhost:5173"}, allowCredentials = "true") // permite o frontend Vite
public class FuncionarioController {

    private final FuncionarioService service;

    public FuncionarioController(FuncionarioService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<FuncionarioDTO> criar(@RequestBody @Valid FuncionarioDTO dto) {
        FuncionarioDTO criado = service.criar(dto);
        return ResponseEntity.created(URI.create("/api/funcionarios/" + criado.id())).body(criado);
    }

    @GetMapping
    public ResponseEntity<List<FuncionarioDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FuncionarioDTO> buscar(@PathVariable("id") Long id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FuncionarioDTO> atualizar(@PathVariable("id") Long id, @RequestBody @Valid FuncionarioDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable("id") Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
