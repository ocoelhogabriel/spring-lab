# Módulo s04_tdd

## 1. O Conceito: Test-Driven Development

O TDD é uma disciplina de desenvolvimento onde os **testes são escritos ANTES** do código de produção, seguindo o ciclo:

1. **🔴 Red**: Escrever um teste que falha (o código ainda não existe).
2. **🟢 Green**: Implementar o MÍNIMO necessário para o teste passar.
3. **🔵 Refactor**: Limpar o código sem alterar o comportamento (testes continuam verdes).

## 2. Exemplos Implementados

### `ValidadorIsbn` + `ValidadorIsbnTest`

Validador ISBN-13 construído passo a passo via TDD:

- **Passo 1 (Red)**: Testes para rejeitar null, vazio, tamanho incorreto.
- **Passo 2 (Green)**: Testes com ISBNs válidos (`978-3-16-148410-0`, `978-0-13-235088-4`).
- **Passo 3 (Red→Green)**: Teste para rejeitar checksum inválido.

### `CalculadoraEstatistica` + `CalculadoraEstatisticaTest`

Cálculo de média aritmética com tratamento de lista vazia.

## 3. Como Testar

```bash
mvn test -Dtest="ValidadorIsbnTest,CalculadoraEstatisticaTest"
```

## 4. Trade-offs

| Aspecto                  | Com TDD                                 | Sem TDD                             |
| ------------------------ | --------------------------------------- | ----------------------------------- |
| Velocidade inicial       | ❌ Mais lenta                           | ✅ Mais rápida                      |
| Confiança em refactoring | ✅ Alta (testes como rede de segurança) | ❌ Baixa (medo de quebrar)          |
| Cobertura de testes      | ✅ Próxima de 100%                      | ❌ Variável                         |
| Design do código         | ✅ Testável por construção              | ❌ Frequentemente difícil de testar |
