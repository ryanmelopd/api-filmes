# API Filmes

API REST para cadastrar, consultar, atualizar e remover filmes, com operações para consultar os filmes mais bem e pior avaliados.

## Tecnologias

- Java 21
- Spring Boot 4.2.1 (Web MVC, Data JPA, Validation)
- MariaDB
- Lombok
- Springdoc OpenAPI (Swagger UI)
- Maven

## Como rodar

Pré-requisitos: JDK 21, MariaDB e Maven.

**1. Crie o banco e o usuário** no MariaDB:

```sql
CREATE USER 'seu_usuario'@'localhost'
IDENTIFIED BY 'sua_senha';

GRANT ALL PRIVILEGES ON seu_usuario.*
TO 'api_filmes'@'localhost';
```

**2. Defina as variáveis de ambiente e inicie a aplicação:**

```bash
export DB_USERNAME=seu_usuario
export DB_PASSWORD=sua_senha
./mvnw spring-boot:run
```

No IntelliJ, configure `DB_USERNAME` e `DB_PASSWORD` em **Run → Edit Configurations → Environment variables**.

A conexão está configurada em `src/main/resources/application.yaml` para `localhost:3306`, banco `api_filmes`. A opção `createDatabaseIfNotExist=true` solicita ao driver MariaDB a criação do banco caso ele não exista; para isso, o usuário precisa ter permissão para criar bancos. O procedimento acima cria o banco previamente e concede acesso somente a ele.

O Hibernate está configurado com `ddl-auto: update`, atualizando a estrutura das tabelas conforme as entidades.

A API fica disponível em `http://localhost:8080`.

A documentação interativa do Swagger UI fica em `http://localhost:8080/swagger-ui/index.html`.

## Endpoints

Todas as rotas começam com `/v1/filmes`.

| **Método** | **Rota** | **Descrição** |
| ---------- | -------- | ------------- |
| POST | `/v1/filmes` | Cadastra um filme |
| GET | `/v1/filmes` | Lista todos os filmes |
| GET | `/v1/filmes/{id}` | Busca um filme por ID |
| PUT | `/v1/filmes/{id}` | Atualiza todos os dados de um filme |
| PATCH | `/v1/filmes/{id}` | Atualiza parcialmente um filme |
| DELETE | `/v1/filmes/{id}` | Remove um filme |
| GET | `/v1/filmes/melhores-avaliados` | Lista filmes com nota IMDb igual ou superior a 8.0 |
| GET | `/v1/filmes/melhor-avaliado` | Retorna o filme com a maior nota IMDb |
| GET | `/v1/filmes/pior-avaliado` | Retorna o filme com a menor nota IMDb |

## Dados do filme

Os campos utilizados nos DTOs e na entidade são:

- `titulo`: título do filme (obrigatório no cadastro).
- `genero`: gênero do filme (obrigatório no cadastro).
- `anoDeLancamento`: ano de lançamento (obrigatório e positivo no cadastro).
- `notaIMDB`: nota IMDb (obrigatória e maior ou igual a zero no cadastro).

O cadastro (`POST`) e a atualização completa (`PUT`) recebem os campos por meio de `FilmeRequestDto`. A atualização parcial (`PATCH`) recebe `FilmePatchDto`: somente os campos enviados e não nulos são alterados.

## Exemplos

**Cadastrar um filme:**

```bash
curl -X POST http://localhost:8080/v1/filmes \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Interestelar",
    "genero": "Ficção científica",
    "anoDeLancamento": 2014,
    "notaIMDB": 8.7
  }'
```

**Listar todos os filmes:**

```bash
curl http://localhost:8080/v1/filmes
```

**Buscar por ID:**

```bash
curl http://localhost:8080/v1/filmes/1
```

**Atualizar parcialmente a nota:**

```bash
curl -X PATCH http://localhost:8080/v1/filmes/1 \
  -H "Content-Type: application/json" \
  -d '{
    "notaIMDB": 9.0
  }'
```

**Listar os mais bem avaliados:**

```bash
curl http://localhost:8080/v1/filmes/melhores-avaliados
```
