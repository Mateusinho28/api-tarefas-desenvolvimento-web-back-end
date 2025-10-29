# API de Tarefas

Projeto Spring Boot (Java 17) com CRUD de tarefas.

## Requisitos
- JDK 17
- Maven (mvnw incluso)
- MySQL 8 (ou use H2 comentado no `application.properties`)

## Configuração
Edite `src/main/resources/application.properties` com seu usuário/senha MySQL.
Crie o schema se necessário:
```sql
CREATE DATABASE IF NOT EXISTS tarefas_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## Rodando
```bash
# Windows
mvnw.cmd spring-boot:run
# Linux/Mac
./mvnw spring-boot:run
```

## Endpoints
- `POST /tarefas`
- `GET /tarefas`
- `GET /tarefas/{id}`
- `PUT /tarefas/{id}`
- `DELETE /tarefas/{id}`

### Exemplo de JSON
```json
{
  "nome": "Desenvolvimento da API",
  "dataEntrega": "2025-12-12",
  "responsavel": "Mateus 4755436"
}
```
