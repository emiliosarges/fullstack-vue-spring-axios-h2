package com.emilio.funcionarios.domain.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Camada: Entity (Modelo de domínio mapeado para o banco via JPA).
 * Responsabilidade: representar a tabela 'funcionarios' no banco.
 * Comunicação: utilizada por Repository (JPA) e pelo DAO/Service para persistência e regras.
 */
@Entity
@Table(name = "funcionarios")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(nullable = false, unique = true, length = 120)
    private String email;

    @Column(nullable = false, length = 80)
    private String cargo;

    @Column(nullable = false)
    private Double salario;
}
