package com.emilio.funcionarios.infra.repository;

import com.emilio.funcionarios.domain.entity.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Camada: Repository (JPA).
 * Responsabilidade: operações de CRUD no banco de dados.
 * Comunicação: O DAO usa o Repository; o Service chama o DAO; o Controller chama o Service.
 */
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
    Optional<Funcionario> findByEmail(String email);
}
