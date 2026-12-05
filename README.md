<h1 align="center"> API Posto de Combustível </h1>

API REST para cadastro de combustíveis, bombas e abastecimentos de um posto de combustível.

<p align="center">
  <img src="https://github.com/veigarj/apijavaspringposto/blob/main/img.png" width="80%">
</p>

## 🚀 Tecnologias

- Java 24
- Spring Boot 3.5.4 (Web, Data JPA)
- Banco de dados H2 (arquivo local)
- Swagger / OpenAPI (springdoc)
- Lombok
- Maven (com wrapper incluso)

## ▶️ Como rodar

Pré-requisitos: Java 24.

```bash
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.

- Documentação interativa (Swagger UI): `http://localhost:8080/swagger-ui.html`
- Console do banco H2: `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:file:./data/posto_db`, usuário `sa`, senha em branco)

O banco H2 é criado em arquivo local (`./data/posto_db`) e as tabelas são criadas e atualizadas automaticamente.

## 📌 Endpoints

### Abastecimento

| Método | Rota | Descrição |
| ------ | ---- | --------- |
| POST | `/abastecimento?quantidadeEmLitros={litros}&idBomba={id}` | Registra um abastecimento |
| GET | `/abastecimento` | Lista todos os abastecimentos |

### Bombas de combustível

| Método | Rota | Descrição |
| ------ | ---- | --------- |
| POST | `/bombasDeCombustivel` | Cadastra uma bomba (JSON no corpo) |
| GET | `/bombasDeCombustivel` | Lista todas as bombas |
| GET | `/bombasDeCombustivel/{id}` | Busca uma bomba por id |
| DELETE | `/bombasDeCombustivel/{id}` | Remove uma bomba por id |
| PUT | `/bombasDeCombustivel/{id}` | Altera uma bomba por id (JSON no corpo) |

### Tipos de combustível

| Método | Rota | Descrição |
| ------ | ---- | --------- |
| POST | `/tiposDeCombustivel` | Cadastra um tipo de combustível (JSON no corpo) |
| GET | `/tiposDeCombustivel` | Lista todos os tipos |
| GET | `/tiposDeCombustivel/{id}` | Busca um tipo por id |
| DELETE | `/tiposDeCombustivel/{id}` | Remove um tipo por id |
| PUT | `/tiposDeCombustivel?id={id}` | Altera um tipo por id (JSON no corpo) |

## 🧪 Testes

```bash
./mvnw test
```
