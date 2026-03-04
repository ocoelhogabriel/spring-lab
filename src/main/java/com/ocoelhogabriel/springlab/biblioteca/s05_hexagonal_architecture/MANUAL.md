# Módulo s05_hexagonal_architecture

## 1. O Problema

Sistemas tradicionais acoplam profundamente a regra de negócio às decisões de infraestrutura (banco de dados, frameworks web, mensagerias). Quando precisamos atualizar uma dependência (ex: migrar do Spring Data JPA pro JDBC puro) precisamos alterar as regras do Domínio do negócio.

## 2. A Solução Aplicada

A Arquitetura Hexagonal (Ports & Adapters) inverte esse controle. O núcleo (Core Domain) desconhece totalmente a existência da web ou de persistência:

- **Domínio Puro (`domain`)**: Entidades ricas (`Livro`, `Autor`) que carregam Regras e Exceções (ex: `LivroNaoEncontradoException`). Regras validam o próprio estado interno delas. Nenhuma classe anota `@Entity` ou `@Service`. Importa-se apenas de `java.util`.
- **Portas de Entrada (Use Cases)**: Interfaces que descrevem como o mundo externo usa o seu sistema (`GestaoLivroUseCase`).
- **Portas de Saída**: Interfaces que descrevem o que o sistema precisa do mundo pra funcionar (`LivroRepositoryPort`).

Em volta do domínio central reside a **Aplicação (`application`)**:

- Implementa Use Cases usando Domínio puro.

E mais externamente reside a **Infraestrutura (`infra/adapters`)**:

- Adapta e injeta tecnologias concretas (`LivroController`, `LivroJpaEntity`, `LivroDatabaseAdapter`) nas portas definidas pelo Domínio.

O código respeita estritamente esta ordem, provada pelas Fitness Functions do pacote `s07_archunit_governance`.

## 3. Como executar via testes unitários

Vá para a pasta central de testes isolados de modelo sem rodar framework:
`mvn test -Dtest=LivroDomainTest`

## 4. Como testar via Spring Boot

Para carregar e testar o loop de Injeção de Dependências guiado pela classe `LivroConfig` execute:
`mvn test -Dtest=LivroIntegrationTest`

## 5. Trade-offs

A desvantagem visível é uma explosão artificial de classes/mapeadores (`LivroJpaEntity` copiando tudo de `Livro` do Domain e classes de Request Web copiando tudo pra `Livro`). É burocrático, porém extremamente blindado contra deterioração do Core Business na longevidade de grandes projetos.
