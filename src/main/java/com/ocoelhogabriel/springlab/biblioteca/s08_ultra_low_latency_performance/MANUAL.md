# Módulo s08_ultra_low_latency_performance

## 1. Ultra-Low Latency (ULL) — Garbage Collector Pause e Zero-Allocation

### O Problema

A JVM utiliza um **Garbage Collector (GC)** para reciclar memória ocupada por objetos que já não possuem referências ativas. Embora eficiente para a maioria das aplicações, o GC introduz **pausas imprevisíveis** (_Stop-The-World pauses_) que podem variar de dezenas de microssegundos a centenas de milissegundos, dependendo do coletor configurado (G1, ZGC, Shenandoah) e da pressão de alocação.

Em sistemas de **Ultra-Low Latency** — como motores de trading de alta frequência (HFT), gateways de mensageria em tempo real ou processadores de eventos de risco — uma pausa de 10ms pode significar perda financeira direta. Nesses contextos, o objetivo do engenheiro é **eliminar completamente a alocação de objetos no hot-path** (o caminho crítico de execução), reduzindo a pressão sobre o GC a zero.

### A Solução: Zero-Allocation com Object Pool e Arrays Primitivos

A classe `ProcessadorReservasZeroAlloc` demonstra esta técnica:

- **Pré-alocação no arranque (warm-up)**: Toda a memória necessária é alocada uma ÚNICA vez no construtor, usando `long[]`, `int[]` em vez de `List<Long>`, `List<Integer>`.
- **Hot-path sem `new`**: Durante o processamento, nenhum objeto é instanciado. Apenas se escrevem valores em posições pré-alocadas dos arrays.
- **Reutilização via cursor reset**: Em vez de `clear()` e re-alocar, simplesmente se reseta o cursor para posição 0.

### Anti-pattern: `ProcessadorReservasAlocador`

A classe oposta usa `new Reserva(...)` em cada chamada, acumulando objetos num `ArrayList`. Em 1M de chamadas, gera ~40-50MB de lixo efêmero que o GC precisa varrer.

### Trade-offs

| Aspecto            | Alocação Massiva                  | Zero-Allocation          |
| ------------------ | --------------------------------- | ------------------------ |
| Legibilidade       | ✅ Alta (Records, List)           | ❌ Baixa (arrays crus)   |
| SOLID/Clean Code   | ✅ Respeita                       | ❌ Viola SRP, OCP        |
| Latência p99       | ❌ 10-100ms (GC pauses)           | ✅ <1μs determinístico   |
| Consumo de Memória | ❌ Cresce linearmente             | ✅ Fixo (pré-alocado)    |
| Uso recomendado    | Apps empresariais (99% dos casos) | HFT, real-time streaming |

---

## 2. High-Performance com Spring Data JPA — O Problema N+1

### O Problema

Quando uma entidade JPA possui uma relação `@OneToMany` com `FetchType.LAZY` (padrão), o Hibernate carrega a coleção filha **apenas quando ela é acessada**. Isso parece eficiente, mas numa iteração sobre N entidades pai, dispara **N queries adicionais** para carregar as coleções filhas:

```
SELECT * FROM livros;           -- 1 query (retorna 10 livros)
SELECT * FROM avaliacoes WHERE livro_id = 1;  -- +1
SELECT * FROM avaliacoes WHERE livro_id = 2;  -- +1
...
SELECT * FROM avaliacoes WHERE livro_id = 10; -- +1
-- Total: 11 queries para 10 livros
```

Em produção com 1000 livros, são 1001 queries. Latência degradada por ordens de magnitude.

### Solução 1: JOIN FETCH

```java
@Query("SELECT DISTINCT l FROM LivroJpa l JOIN FETCH l.avaliacoes")
List<LivroJpa> findAllComAvaliacoes();
```

Uma **ÚNICA query SQL** com `LEFT JOIN` que traz tudo de uma vez. Elimina o N+1, mas as entidades ainda entram no Persistence Context (managed state), consumindo memória e ativando dirty-checking.

### Solução 2: DTO Projection

```java
@Query("SELECT new ...LivroResumoDTO(l.id, l.titulo, ..., COUNT(a), AVG(a.nota)) ...")
List<LivroResumoDTO> findAllResumos();
```

O Hibernate devolve **records imutáveis** (DTOs) em vez de entidades. Estas instâncias **não entram no Persistence Context**, eliminando:

- Dirty-checking (não há snapshot para comparar)
- Overhead de memória do managed state
- Risco de LazyInitializationException fora da sessão

### Diferença: Entidades vs. DTOs em Consultas Massivas

| Aspecto              | Entidade `findAll()`        | DTO Projection              |
| -------------------- | --------------------------- | --------------------------- |
| Managed State        | ✅ Sim (Hibernate rastreia) | ❌ Não                      |
| Dirty-Checking       | ✅ Ativo                    | ❌ Desativado               |
| Memória por registro | ~500-800 bytes              | ~100-200 bytes              |
| Escrita no BD        | ✅ Possível (`save()`)      | ❌ Somente leitura          |
| Uso recomendado      | CRUD, write-path            | Listagens, dashboards, APIs |

---

## 3. Como Executar

### Testes ULL (Java Puro — sem Spring)

```bash
mvn test -Dtest=ProcessadorReservasUllTest
```

### Testes JPA (Spring Boot + H2)

```bash
mvn test -Dtest=N1QueryProblemTest
```

### Todos os testes do módulo

```bash
mvn test -Dtest="ProcessadorReservasUllTest,N1QueryProblemTest"
```
