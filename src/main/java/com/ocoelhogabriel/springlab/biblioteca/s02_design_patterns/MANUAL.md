# Módulo s02_design_patterns

## 1. O Conceito: Padrões de Projeto GoF

Os 23 padrões GoF (Gang of Four) são soluções reutilizáveis para problemas recorrentes em design orientado a objetos. Este módulo demonstra padrões aplicados ao domínio de uma Biblioteca.

## 2. Exemplos Implementados

### 2.1 Cenário: Cálculo de Multas por Atraso

O mesmo problema resolvido com 3 abordagens contrastantes:

| Abordagem                     | Pacote                | Classe Principal             | Princípio                                 |
| ----------------------------- | --------------------- | ---------------------------- | ----------------------------------------- |
| **Bad Practice** (Procedural) | `multas.bad_practice` | `CalculadoraMultaProcedural` | if/else encadeado — viola OCP e SRP       |
| **Strategy Pattern**          | `multas.strategy`     | `CalculadoraMultaStrategy`   | Regras como objetos intercambiáveis (OCP) |
| **Decorator Pattern**         | `multas.decorator`    | `CalculadorBase` + wrappers  | Composição incremental de comportamento   |

As 3 implementações compartilham a mesma interface `CalculadoraMulta` e são testadas comparativamente no `CalculadoraMultaTest`, provando que produzem os mesmos resultados.

### 2.2 Cenário: Processador de Pagamentos (Refatoração Legada)

| Pacote                         | Conteúdo                                                                                                    |
| ------------------------------ | ----------------------------------------------------------------------------------------------------------- |
| `proccess_pagaments.legado`    | Código monolítico (God Class `ProcessadorPagamento`)                                                        |
| `proccess_pagaments.refactory` | Refatorado com Strategy (`EstrategiaPagamento`), Repository (`TransacaoRepository`), Observer (`Notificar`) |

## 3. Como Testar

```bash
mvn test -Dtest=CalculadoraMultaTest
```

## 4. Trade-offs

| Padrão     | Quando Usar                              | Quando Evitar                             |
| ---------- | ---------------------------------------- | ----------------------------------------- |
| Strategy   | Algoritmos intercambiáveis em runtime    | Poucas variações fixas (over-engineering) |
| Decorator  | Adicionar comportamento incrementalmente | Muitas camadas (difícil debugar)          |
| Procedural | Protótipos rápidos                       | Produção (impossível manter)              |
