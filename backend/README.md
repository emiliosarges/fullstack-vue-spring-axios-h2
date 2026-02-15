# Backend (Spring Boot + H2 + JPA)

## Requisitos
- Java 17
- Maven 3.9+

## Rodando
```bash
mvn spring-boot:run
# API em http://localhost:8080
# H2 console em http://localhost:8080/h2-console  (JDBC URL: jdbc:h2:mem:funcionariosdb)
```

## Endpoints
- `GET    /api/funcionarios`
- `GET    /api/funcionarios/{id}`
- `POST   /api/funcionarios`
- `PUT    /api/funcionarios/{id}`
- `DELETE /api/funcionarios/{id}`

## Camadas
- `api.controller` -> recebe HTTP do frontend (Axios)
- `domain.service` -> regras/orquestração
- `infra.dao` -> acesso a dados (chama Repository)
- `infra.repository` -> JPA
- `domain.entity` -> modelo JPA
- `domain.dto` -> transporte entre camadas/API
- `api.handler` -> tratamento global de erros
