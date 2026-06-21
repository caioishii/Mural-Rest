# Mural REST

API RESTful para o mural de mensagens, usando Spring Boot, Spring Security e JWT.

* Especificação OpenAPI (Swagger) em: http://localhost:8080/swagger-ui/index.html

## Endpoints

| Método | URI               | Descrição                          | Autenticação |
|--------|-------------------|-------------------------------------|--------------|
| POST   | /api/auth/login   | Autentica e retorna um token JWT    | Não          |
| GET    | /api/mensagens    | Lista as mensagens do mural         | Sim (Bearer) |
| POST   | /api/mensagens    | Posta uma nova mensagem             | Sim (Bearer) |
| GET    | /api/user         | Lista os usuários cadastrados       | Sim (Bearer) |

## Banco de dados

A aplicação usa MySQL. Crie o banco antes de iniciar:

```sql
CREATE DATABASE muralrest;
```

Ajuste usuário e senha em `src/main/resources/application.properties` se necessário.

## Executando

```bash
./mvnw spring-boot:run
```

Na primeira execução são criados dois usuários (`admin`/`admin` e `user`/`user`) e algumas mensagens de exemplo.

## Testando com Postman

1. `POST /api/auth/login` com corpo `{"username": "admin", "password": "admin"}` e copie o token retornado.
2. Nas demais requisições, adicione o header `Authorization: Bearer <token>`.
3. `GET /api/mensagens` lista as mensagens.
4. `POST /api/mensagens` com corpo `{"from": "...", "to": "...", "message": "..."}` cria uma nova mensagem.
