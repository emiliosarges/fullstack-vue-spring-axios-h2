package com.emilio.funcionarios;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da aplicação Spring Boot.
 * Responsabilidade: inicializar o contexto Spring e subir o servidor embutido (Tomcat).
 * Comunicação: Esta classe não conversa diretamente com outras camadas; ela só inicia a aplicação.
 */
@SpringBootApplication
public class FuncionariosApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(FuncionariosApiApplication.class, args);
    }
}
