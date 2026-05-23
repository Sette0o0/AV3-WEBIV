# AV3-WEBIV

## Autenticação

### Login

```http
POST http://localhost:8080/auth/login
```

### Body da requisição

```json
{
  "nomeUsuario": "admin",
  "senha": "admin123"
}
```

Outros usuários disponíveis:

```json
{
  "nomeUsuario": "gerente",
  "senha": "gerente123"
}
```

```json
{
  "nomeUsuario": "vendedor",
  "senha": "vendedor123"
}
```

```json
{
  "nomeUsuario": "cliente",
  "senha": "cliente123"
}
```

---

### Resposta

A API retornará um token JWT.

Exemplo:

```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

---

## Uso do token

Envie o token no header `Authorization` em todas as rotas protegidas.

```http
Authorization: Bearer token_jwt_aqui
```