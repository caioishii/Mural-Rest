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

O usuário e a senha do banco não ficam no código: a aplicação lê as variáveis de ambiente `DB_USERNAME` e `DB_PASSWORD`. Defina-as antes de executar (veja abaixo).

## Executando

Requisitos: Java 21 e MySQL.

Defina as variáveis de ambiente com o usuário e a senha do seu MySQL e inicie a aplicação:

```bash
# Linux / macOS
export DB_USERNAME=seu_usuario
export DB_PASSWORD=sua_senha
./mvnw spring-boot:run
```

```powershell
# Windows (PowerShell)
$env:DB_USERNAME="seu_usuario"
$env:DB_PASSWORD="sua_senha"
.\mvnw.cmd spring-boot:run
```

Em uma IDE (por exemplo, IntelliJ), defina as mesmas variáveis em Run > Edit Configurations > Environment variables.

Na primeira execução são criados dois usuários (`admin`/`admin` e `user`/`user`) e algumas mensagens de exemplo.

## Testando com Postman

1. `POST /api/auth/login` com corpo `{"username": "admin", "password": "admin"}` e copie o token retornado.
2. Nas demais requisições, adicione o header `Authorization: Bearer <token>`.
3. `GET /api/mensagens` lista as mensagens.
4. `POST /api/mensagens` com corpo `{"from": "...", "to": "...", "message": "..."}` cria uma nova mensagem.
