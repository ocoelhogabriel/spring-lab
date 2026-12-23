# Módulo s06_mvc

## 1. O Conceito: Model-View-Controller

O MVC é um padrão arquitetural que separa a aplicação em 3 camadas:

- **Model**: Representação dos dados (entidades, DTOs, records).
- **View**: Apresentação (HTML/Thymeleaf, JSON response).
- **Controller**: Recebe requisições, orquestra a lógica e devolve a view.

## 2. Implementação

### `MembroMvcController` — CRUD REST Completo

Demonstra as 4 operações CRUD:

- `POST /api/s06/membros` — Criar membro (validação de nome obrigatório)
- `GET /api/s06/membros` — Listar todos
- `GET /api/s06/membros/{id}` — Buscar por ID
- `DELETE /api/s06/membros/{id}` — Remover

### `MvcExemplo` — Padrão MVC em Java Puro

Demonstra a separação M-V-C sem framework: `UsuarioModel` (record) + `UsuarioService` + `UsuarioController`.

## 3. Como Testar

```bash
mvn test -Dtest=MembroMvcControllerTest
```

## 4. Trade-offs

| Aspecto       | MVC Monolítico                    | MVC + REST API               |
| ------------- | --------------------------------- | ---------------------------- |
| View          | Server-side (Thymeleaf, JSP)      | Client-side (React, Angular) |
| Acoplamento   | View acoplada ao Controller       | Desacoplado via JSON         |
| Testabilidade | Difícil (precisa renderizar HTML) | Fácil (HTTP status + JSON)   |
| Latência      | Mais baixa (tudo no servidor)     | Mais alta (roundtrip HTTP)   |
