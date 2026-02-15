package com.emilio.funcionarios.infra.dao;

import com.emilio.funcionarios.domain.entity.Funcionario;
import com.emilio.funcionarios.infra.repository.FuncionarioRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * Camada: DAO (Data Access Object).
 * Responsabilidade: encapsular o acesso ao repositório JPA (ponto único para consultas/persistência).
 * Comunicação: Service chama o DAO; o DAO conversa com o Repository/JPA.
 */
@Component
public class FuncionarioDAO {

    private final FuncionarioRepository repository;

    public FuncionarioDAO(FuncionarioRepository repository) {
        this.repository = repository;
    }

    public Funcionario salvar(Funcionario f) {
        return repository.save(f);
    }

    public List<Funcionario> listarTodos() {
        return repository.findAll();
    }

    public Optional<Funcionario> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Optional<Funcionario> buscarPorEmail(String email) {
        return repository.findByEmail(email);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    public boolean existePorId(Long id) { return repository.existsById(id); }
}
