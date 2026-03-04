# Módulo s07_archunit_governance

## 1. O Problema

Com o crescimento rápido de uma aplicação e a entrada de múltiplos desenvolvedores, a aderência à arquitetura pretendida (como a Arquitetura Hexagonal, onde o domínio é central e isolado) frequentemente sofre degradação. É comum ver _vazamento de abstração_: importações de frameworks, bibliotecas do ecossistema Web (ex: `javax.servlet`, `@Service`, `@Autowired`) ou de persistência em código de Core Domain puro.

## 2. A Solução Aplicada

O uso do **ArchUnit**, uma ferramenta de Governança Arquitetural via código (Fitness Functions). Através dele, criamos testes unitários automatizados que interagem com o bytecode das classes compiladas validando regras como:

- O pacote de Domínio (`domain`) nunca pode importar dependências do pacote de Infraestrutura (`infra`).
- O pacote de Domínio não deve conhecer nada do ecossistema do Spring (`org.springframework..`) nem `java.sql`.
  Isso garante a _Dupla Execução_, embutindo as restrições arquiteturais diretamente no Pipeline da aplicação.

## 3. Como testar via Spring Boot (Integração de Bibliotecas no Processo)

Rodando o comando:
`mvn test -Dtest=HexagonalArchitectureTest`

Como os testes interagem com o classpath estático via JUnit 5, eles não precisam instanciar o `@SpringBootTest`, sendo testes rápidos que bloqueiam infrações no momento da compilação.

## 4. Trade-offs

- **Desvantagem:** Configuração inicial chata, quebras constantes de pipeline caso desenvolvedores não dominem o padrão adotado na escrita das regras, refatorações profundas geram muito trabalho de atualização nas regras de ArchUnit.
- **Vantagem:** Inestimável como ferramenta de documentação auto-explicativa (e infalível) de "como programar no projeto" protegendo o isolamento de domínio. Escalabilidade infinita segura para N novos engenheiros.
