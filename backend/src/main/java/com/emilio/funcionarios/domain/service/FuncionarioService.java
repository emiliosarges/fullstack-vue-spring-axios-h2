package com.emilio.funcionarios.domain.service;

import com.emilio.funcionarios.domain.dto.FuncionarioDTO;
import com.emilio.funcionarios.domain.entity.Funcionario;
import com.emilio.funcionarios.infra.dao.FuncionarioDAO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Camada: Service (regras de negócio / orquestração).
 * Responsabilidade: validar, aplicar regras e orquestrar DAO/Repository.
 * Comunicação: Controller chama o Service; Service chama o DAO; converte DTO <-> Entity.
 */
@Service
public class FuncionarioService {

    private final FuncionarioDAO dao;

    public FuncionarioService(FuncionarioDAO dao) {
        this.dao = dao;
    }

    // Conversões simples (poderia ser feito com MapStruct, aqui mantemos manual para fins didáticos)
    private Funcionario toEntity(FuncionarioDTO dto) {
        return Funcionario.builder()
                .id(dto.id())
                .nome(dto.nome())
                .email(dto.email())
                .cargo(dto.cargo())
                .salario(dto.salario())
                .build();
    }

    private FuncionarioDTO toDTO(Funcionario e) {
        return new FuncionarioDTO(e.getId(), e.getNome(), e.getEmail(), e.getCargo(), e.getSalario());
    }

    @Transactional
    public FuncionarioDTO criar(FuncionarioDTO dto) {
        // Regras simples de exemplo: email único
        dao.buscarPorEmail(dto.email()).ifPresent(f -> {
            throw new IllegalArgumentException("Email já cadastrado.");
        });
        Funcionario salvo = dao.salvar(toEntity(dto));
        return toDTO(salvo);
    }

    @Transactional(readOnly = true)
    public List<FuncionarioDTO> listar() {
        return dao.listarTodos().stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public FuncionarioDTO buscar(Long id) {
        Funcionario f = dao.buscarPorId(id).orElseThrow(() -> new IllegalArgumentException("Funcionário não encontrado."));
        return toDTO(f);
    }

    @Transactional
    public FuncionarioDTO atualizar(Long id, FuncionarioDTO dto) {
        Funcionario existente = dao.buscarPorId(id).orElseThrow(() -> new IllegalArgumentException("Funcionário não encontrado."));
        // Atualiza campos básicos
        existente.setNome(dto.nome());
        existente.setCargo(dto.cargo());
        existente.setSalario(dto.salario());
        if (!existente.getEmail().equals(dto.email())) {
            // Se e-mail mudou, verifica unicidade
            dao.buscarPorEmail(dto.email()).ifPresent(f -> { throw new IllegalArgumentException("Email já cadastrado."); });
            existente.setEmail(dto.email());
        }
        return toDTO(dao.salvar(existente));
    }

    @Transactional
    public void deletar(Long id) {
        if (!dao.existePorId(id)) throw new IllegalArgumentException("Funcionário não encontrado.");
        dao.deletar(id);
    }
}
