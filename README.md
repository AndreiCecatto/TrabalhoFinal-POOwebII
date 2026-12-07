# GameShelf API

API REST para catálogo e avaliação de jogos, desenvolvida para a disciplina de **Programação Orientada a Objetos para Web**.

O sistema permite consultar o catálogo, filtrar jogos por título ou plataforma, cadastrar jogos como administrador e avaliar jogos com nota de 1 a 5 como usuário autenticado.

## Tecnologias

- Java 21
- Spring Boot 3.5
- Spring Web, Spring Data JPA/Hibernate e Bean Validation
- PostgreSQL + Flyway
- Spring Security + JWT (Auth0 java-jwt)
- Springdoc OpenAPI / Swagger UI
- Maven
- JUnit 5 + MockMvc
- Postman / Newman

## Estrutura

```text
src/main/java/br/ufsm/gameshelf/
├── controller/   Controllers REST
├── dto/          Entrada e saída de dados
├── infra/        Segurança, Swagger, carga inicial, exceções e erros
├── model/        Entidades JPA
├── repository/   Interfaces JpaRepository
├── service/      Regras de negócio
└── GameShelfApplication.java

src/main/resources/
├── db/migration/ V1, V2 e V3 do Flyway
└── application.properties

postman/          Coleção e ambiente do Postman
```

## Como rodar

Pré-requisitos: Java 21 ou superior e PostgreSQL.

1. Crie o banco `gameshelf`:

```sql
CREATE DATABASE gameshelf;
```

2. Confira as credenciais em `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/gameshelf
spring.datasource.username=postgres
spring.datasource.password=1234
```

3. Abra a pasta do projeto no IntelliJ e aguarde a importação do Maven.
4. Selecione a configuração **GameShelfApplication** e clique em **Run**.

Na primeira execução, o Flyway cria as tabelas e o `DataInitializer` insere os usuários e os jogos de exemplo.

## Endereços

- **API:** `http://localhost:8080/gameshelf`
- **Swagger:** `http://localhost:8080/gameshelf/swagger-ui/index.html`
- **OpenAPI:** `http://localhost:8080/gameshelf/v3/api-docs`

## Usuários de teste

| Login  | Senha     | Permissão  |
|--------|-----------|------------|
| admin  | admin123  | ROLE_ADMIN |
| player | player123 | ROLE_USER  |

## Endpoints

### Autenticação

| Método | Endpoint | Acesso | Descrição |
|--------|----------|--------|-----------|
| POST | `/auth/login` | Público | Autentica e retorna o token JWT |
| POST | `/auth/register` | Público | Cadastra um usuário com `ROLE_USER` |
| GET | `/auth/me` | Autenticado | Retorna o usuário do token |

### Jogos

| Método | Endpoint | Acesso | Descrição |
|--------|----------|--------|-----------|
| GET | `/jogos` | Público | Lista jogos; aceita `titulo` e `plataforma` |
| GET | `/jogos/{id}` | Público | Busca jogo pelo ID |
| GET | `/jogos/uuid/{uuid}` | Público | Busca jogo pelo UUID |
| POST | `/jogos` | `ROLE_ADMIN` | Cadastra um jogo |
| PUT | `/jogos/{id}` | `ROLE_ADMIN` | Atualiza todos os dados |
| PATCH | `/jogos/{id}` | `ROLE_ADMIN` | Atualiza parcialmente |
| DELETE | `/jogos/{id}` | `ROLE_ADMIN` | Exclui o jogo e suas avaliações |
| GET | `/jogos/{id}/avaliacoes` | Público | Lista as avaliações do jogo |
| POST | `/jogos/{id}/avaliacoes` | Autenticado | Avalia o jogo |

### Avaliações

| Método | Endpoint | Acesso | Descrição |
|--------|----------|--------|-----------|
| GET | `/avaliacoes/{id}` | Público | Busca uma avaliação |
| GET | `/avaliacoes/minhas` | Autenticado | Lista as avaliações do usuário |
| PUT | `/avaliacoes/{id}` | Dono ou admin | Atualiza uma avaliação |
| DELETE | `/avaliacoes/{id}` | Dono ou admin | Exclui uma avaliação |

### Usuários

| Método | Endpoint | Acesso | Descrição |
|--------|----------|--------|-----------|
| GET | `/usuarios` | `ROLE_ADMIN` | Lista os usuários |
| GET | `/usuarios/{id}` | `ROLE_ADMIN` | Busca usuário pelo ID |

## Postman

Importe os arquivos da pasta `postman/`:

- `GameShelf.postman_collection.json`
- `GameShelf.postman_environment.json`

Selecione o ambiente **GameShelf - Local** e execute a coleção na ordem das pastas.

## Testes

Execute `mvn test` ou o ciclo `test` no painel Maven do IntelliJ.

Os testes usam H2 em memória apenas no perfil de teste e cobrem listagem pública, autenticação, validação, duplicidade e avaliações.

## Banco de dados

O schema é criado pelo Flyway com as migrations `V1`, `V2` e `V3`. O Hibernate está com `ddl-auto=validate`, então apenas valida as entidades contra as tabelas existentes.

> As senhas e a chave JWT são de desenvolvimento local. Em produção, use variáveis de ambiente.
