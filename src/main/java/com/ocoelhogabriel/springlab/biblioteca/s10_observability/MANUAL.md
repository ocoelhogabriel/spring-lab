# Módulo s10_observability

## 1. O Conceito: Os 3 Pilares da Observabilidade

A observabilidade de um sistema distribuído assenta em **3 pilares**:

- **Logs Estruturados**: Mensagens de texto com contexto rico (JSON, MDC tags).
- **Métricas**: Contadores, histogramas, gauges (Micrometer → Prometheus/Grafana).
- **Traces**: Rastreamento distribuído com TraceID/SpanID propagado entre serviços.

## 2. O Problema que Resolve

Em arquiteturas monolíticas, um `e.printStackTrace()` basta para debugar. Em sistemas distribuídos com mensageria assíncrona (como o módulo s09), uma requisição REST passa por N serviços e filas. Sem um **TraceID** propagado, é impossível correlacionar logs de serviços diferentes para a mesma requisição do utilizador.

## 3. Implementação

### MDC (Mapped Diagnostic Context)

O `ObservabilidadeController` injeta tags customizadas nos logs:

```java
MDC.put("usuarioId", usuarioId);  // Custom tag
MDC.put("operacao", "ping");       // Custom tag
// traceId e spanId são injetados AUTOMATICAMENTE pelo Micrometer Tracing
```

Estes campos aparecem em cada linha de log, permitindo filtrar no Kibana/Grafana Loki:

```
{"traceId":"abc123", "spanId":"def456", "usuarioId":"USR-42", "msg":"Requisição /ping recebida"}
```

### Custom Metrics via Micrometer

```java
Counter.builder("observabilidade.ping.total")
    .tag("modulo", "s10")
    .register(meterRegistry);
```

Consulta via Actuator: `GET /actuator/metrics/observabilidade.ping.total`
Scrape via Prometheus: `GET /actuator/prometheus`

### Configuração no application.yaml

```yaml
management:
  endpoints:
    web:
      exposure:
        include: "*"
  tracing:
    sampling:
      probability: 1.0 # 100% em dev, <0.1 em produção
```

## 4. Como Testar

```bash
# Testes de integração
mvn test -Dtest=ObservabilidadeControllerTest

# Execução manual (com Spring Boot)
mvn spring-boot:run
curl -H "X-Usuario-Id: USR-42" http://localhost:8080/api/observabilidade/ping
curl http://localhost:8080/actuator/metrics/observabilidade.ping.total
```

## 5. Trade-offs

| Aspecto                 | Sem Observabilidade      | Com Observabilidade                          |
| ----------------------- | ------------------------ | -------------------------------------------- |
| Debug em produção       | ❌ Cego (logs genéricos) | ✅ Correlação por TraceID                    |
| Overhead de performance | Nenhum                   | ~1-3% (serialização de contexto)             |
| Custo de infraestrutura | Nenhum                   | Grafana/Loki/Prometheus stack                |
| Complexidade de código  | Baixa                    | Média (MDC cleanup, metric naming)           |
| Sampling em produção    | N/A                      | Obrigatório (<10% para não afogar o storage) |

**Regra de ouro**: Em dev, sample 100%. Em produção, sample 1-10% e use filtro por header para requests importantes.
