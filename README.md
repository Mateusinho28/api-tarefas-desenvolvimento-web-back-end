# API de Tarefas

Este repositório contém **minha** API de tarefas para a disciplina **Desenvolvimento Web – Back-End**.
Implementei um CRUD simples usando **Spring Boot + Spring Data JPA + MySQL**.

## Stack

* Java 17
* Spring Boot 3
* Spring Data JPA
* MySQL 8
* Maven

## Requisitos

* JDK 17 instalado e configurado (`java -version`)
* MySQL 8 em execução
* Maven (já uso o `mvnw` do projeto)

## Configuração

Edite `src/main/resources/application.properties` com o seu usuário/senha do MySQL.
Crie o banco (uma vez):

```sql
CREATE DATABASE IF NOT EXISTS tarefas_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
```

## Como rodar

```bash
# Windows
mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

Aplicação sobe em `http://localhost:8080`.

## Endpoints

* `POST /tarefas` — cria tarefa
* `GET /tarefas` — lista todas
* `GET /tarefas/{id}` — obtém por id
* `PUT /tarefas/{id}` — atualiza
* `DELETE /tarefas/{id}` — remove

### Exemplo de JSON (usado nos testes do trabalho)

> O responsável inclui meu RU por exigência da atividade.

```json
{
  "nome": "Desenvolvimento da API",
  "dataEntrega": "2025-12-12",
  "responsavel": "Mateus 4755436"
}
```

## Dicas de teste

* Envie o `Content-Type: application/json` nos POST/PUT.
* `dataEntrega` é `LocalDate` → use `YYYY-MM-DD`.
* `DELETE` retorna **204 No Content** quando a remoção ocorre e **404** se o id não existir.

## Notas

* Testado com **Java 17** e **MySQL 8**.
* Os prints usados no relatório/caderno mostram meu RU (4755436), conforme instrução da disciplina.
* Se quiser testar sem Postman, o projeto inclui um `requests.http` (VS Code com a extensão **REST Client**).
