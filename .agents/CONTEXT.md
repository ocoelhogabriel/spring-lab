# Contexto do Projeto: spring-lab

- **O que é:** laboratório de estudos de Java e Spring. Cada tema é um pacote independente, com exemplos, testes e um `MANUAL.md`.
- **Branch Base de PR:** `main`.
- **Repositório público:** nada de credencial, dado real ou detalhe de ambiente pessoal ou de trabalho, nem em exemplo.

## Stack
Java 21, Spring Boot 4.0.2 e Maven pelo wrapper. Testes com JUnit 5, ArchUnit e H2 em memória.

## Comandos
- Testes: `sh ./mvnw test`
- Um teste: `sh ./mvnw test -Dtest=CalculadoraMultaTest`
- Usar o JDK 21 (`JAVA_HOME`).

## Mapa
Tudo em `src/main/java/com/ocoelhogabriel/springlab/biblioteca/`:

| Pacote | Tema |
|---|---|
| `s01_solid_cleancode` | SOLID e Clean Code |
| `s02_design_patterns` | Strategy e Decorator em cálculo de multas; pagamentos antes e depois da refatoração |
| `s03_ddd` | Entidade rica com State Pattern |
| `s04_tdd` | Ciclo Red, Green, Refactor |
| `s05_hexagonal_architecture` | Portas e adaptadores, com REST e JPA |
| `s06_mvc` | Camadas MVC |
| `s07_archunit_governance` | Regras de arquitetura como teste |
| `s08_ultra_low_latency_performance` | Problema N+1 no JPA e código sem alocação |

## Convenções
- Tema novo: pacote `sNN_nome`, com `MANUAL.md` e pelo menos um teste.
- O domínio de `s05` não depende de Spring nem de infraestrutura; o `HexagonalArchitectureTest` verifica isso.

## Atenção
- **A aplicação não sobe sozinha** (`spring-boot:run`): `src/main/resources/application.yaml` aponta para um PostgreSQL local, mas o `pom.xml` só tem o driver do H2. Os testes passam porque usam a configuração própria, com H2.
- O Actuator expõe todos os endpoints de propósito, só para estudo. Não copiar para um projeto real.
