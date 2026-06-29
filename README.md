# 🔐 Sistema de Login — Java + Spring Boot

API REST de autenticação com registro e login de usuários, desenvolvida com **Java, Spring Boot, Spring Security e PostgreSQL**.

## 📚 Sobre o projeto

Projeto desenvolvido para praticar autenticação em APIs REST com Java. O sistema permite registrar usuários com senha criptografada e realizar login com validação de credenciais.

## 🔧 Funcionalidades

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/auth/registrar` | Registra um novo usuário |
| POST | `/auth/login` | Realiza login do usuário |

## 🛡️ Segurança

- Senhas criptografadas com **BCrypt**
- Rotas protegidas com **Spring Security**
- Sessão stateless

## 📝 Exemplos de uso

### Registrar usuário
```json
POST /auth/registrar
{
  "email": "usuario@email.com",
  "senha": "123456"
}
```

### Login
```json
POST /auth/login
{
  "email": "usuario@email.com",
  "senha": "123456"
}
```

## ⚙️ Como rodar

### Pré-requisitos
- Java 17+
- PostgreSQL instalado e rodando
- Maven

### Configuração do banco de dados

1. Crie o banco de dados no PostgreSQL:
```sql
CREATE DATABASE login_db;
```

2. Configure as credenciais em `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/login_db
spring.datasource.username=postgres
spring.datasource.password=SUA_SENHA
```

### Rodando a aplicação

```bash
./mvnw spring-boot:run
```

A API estará disponível em: `http://localhost:8080`

## 🛠️ Tecnologias

- Java 17
- Spring Boot 3.5
- Spring Security
- Spring Data JPA
- PostgreSQL
- Maven

## 👨‍💻 Autor

**Gabriel Pacheco Kiesel**  
[LinkedIn](https://www.linkedin.com/in/gabriel-pacheco-3b637a362/) | [GitHub](https://github.com/gabriellpachecok-lgtm) | [Portfólio](https://gabriellpachecok-lgtm.github.io)
