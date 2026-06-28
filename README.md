# 🎬 Catálogo de Filmes e Séries — API REST

API REST desenvolvida em **Java + Spring Boot** para cadastro e avaliação de filmes e séries, com persistência em **PostgreSQL**.

Este projeto foi construído como parte do meu processo de aprendizado em desenvolvimento backend, aplicando na prática os conceitos de arquitetura em camadas, tratamento de exceções e boas práticas com Spring Data JPA.

---

## 🚀 Funcionalidades

- Cadastro de filmes e séries (título, tipo, gênero, ano de lançamento, nota e status)
- Listagem de todos os itens cadastrados
- Busca de um item específico por ID
- Cálculo da média de notas de todo o catálogo
- Remoção de um item por ID
- Tratamento de erros centralizado, com respostas padronizadas em JSON

---

## 🛠️ Tecnologias utilizadas

- **Java 17**
- **Spring Boot 4**
- **Spring Data JPA** (Hibernate)
- **PostgreSQL**
- **Maven**
- **Lombok**

---

## 🏗️ Arquitetura

O projeto segue a arquitetura em camadas tradicional do Spring Boot:

```
Controller → Service → Repository → Banco de Dados
```

- **Model**: entidade `Midia`, com os enums `TipoMidia`, `Genero` e `Status` representando os campos de opções fixas
- **Repository**: interface `MidiaRepository`, estendendo `JpaRepository`
- **Service**: regras de negócio, incluindo o cálculo da média de notas do catálogo
- **Controller**: endpoints REST, expondo as operações da API
- **Exception**: tratamento centralizado de erros com `@RestControllerAdvice`, retornando respostas JSON estruturadas em vez do erro padrão do Spring

---

## 📍 Endpoints

| Método | Rota                  | Descrição                          |
|--------|------------------------|-------------------------------------|
| POST   | `/midias/criado`       | Cadastra uma nova mídia             |
| GET    | `/midias/lista`        | Lista todas as mídias cadastradas   |
| GET    | `/midias/id/{id}`      | Busca uma mídia específica por ID   |
| GET    | `/midias/medias`       | Retorna a média de notas do catálogo|
| DELETE | `/midias/deletar/{id}` | Remove uma mídia por ID             |

### Exemplo de requisição (POST)

```json
{
    "titulo": "Interestelar",
    "tipo": "FILME",
    "genero": "DRAMA",
    "anoLancamento": 2014,
    "nota": 9.5,
    "status": "ASSISTIDO"
}
```

### Exemplo de erro tratado (GET com ID inexistente)

```json
{
    "timestamp": "2026-06-28T14:30:00",
    "status": 404,
    "error": "Recurso não encontrado",
    "message": "Produto com ID 99 nao encontrado/registrado!"
}
```

---

## ⚙️ Como executar o projeto

### Pré-requisitos
- Java 17+
- Maven
- PostgreSQL instalado e em execução

### Passos

1. Clone o repositório:
```bash
git clone https://github.com/PabLoSWeB/catalogo-filmes-spring-boot.git
```

2. Crie um banco de dados no PostgreSQL (via pgAdmin ou terminal):
```sql
CREATE DATABASE catalogo;
```

3. Crie o arquivo `src/main/resources/application.properties` com as suas configurações de banco (esse arquivo não está incluso no repositório por segurança):
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/catalogo
spring.datasource.username=postgres
spring.datasource.password=sua_senha
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

4. Execute a aplicação:
```bash
./mvnw spring-boot:run
```

5. A API estará disponível em `http://localhost:8080`

---

## 📖 Sobre o desenvolvimento

Este projeto foi construído com apoio da IA Claude (Anthropic) como ferramenta de estudo — usada para tirar dúvidas conceituais, revisar lógica e debugar erros, sempre escrevendo e corrigindo o código eu mesmo. Essa forma de trabalho, com apoio de IA para acelerar o aprendizado e a produtividade sem abrir mão de entender o que está sendo feito, é cada vez mais valorizada no mercado de desenvolvimento.

Este é um projeto de estudo, parte da minha transição de carreira para desenvolvimento backend. Outros projetos do meu portfólio podem ser encontrados no meu [GitHub](https://github.com/PabLoSWeB).

---

## 👤 Autor

**Pablo Ribeiro**
[LinkedIn](https://linkedin.com/in/pablo-ribeiro-3794b1379) · [GitHub](https://github.com/PabLoSWeB)
