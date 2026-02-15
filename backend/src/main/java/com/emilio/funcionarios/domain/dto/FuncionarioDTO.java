package com.emilio.funcionarios.domain.dto;

import jakarta.validation.constraints.*;

/**
 * Camada: DTO (Data Transfer Object).
 * Responsabilidade: transportar dados entre camadas e para a API, evitando expor a Entity diretamente.
 * Comunicação: Controller recebe/enviará este DTO; Service/DAO convertem entre DTO e Entity.
 */
public record FuncionarioDTO(
        Long id,
        @NotBlank(message = "Nome é obrigatório") String nome,
        @Email(message = "Email inválido") @NotBlank(message = "Email é obrigatório") String email,
        @NotBlank(message = "Cargo é obrigatório") String cargo,
        @NotNull(message = "Salário é obrigatório") @Positive(message = "Salário deve ser > 0") Double salario
) {}
