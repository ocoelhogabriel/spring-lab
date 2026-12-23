package com.ocoelhogabriel.springlab.biblioteca.s10_observability.infra.rest;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

/**
 * Controller de demonstração de Observabilidade.
 * Ilustra:
 * 1. Logs Estruturados com MDC (Mapped Diagnostic Context)
 * 2. Custom Metrics via Micrometer Counter
 * 3. Propagação automática de TraceID (via Spring Boot Actuator + Micrometer
 * Tracing)
 */
@RestController
@RequestMapping("/api/observabilidade")
public class ObservabilidadeController {

    private static final Logger log = LoggerFactory.getLogger(ObservabilidadeController.class);
    private final Counter pingCounter;

    public ObservabilidadeController(MeterRegistry meterRegistry) {
        this.pingCounter = Counter.builder("observabilidade.ping.total")
                .description("Total de chamadas ao endpoint /ping")
                .tag("modulo", "s10")
                .register(meterRegistry);
    }

    @GetMapping("/ping")
    public ResponseEntity<Map<String, String>> ping(
            @RequestHeader(value = "X-Usuario-Id", defaultValue = "anonimo") String usuarioId) {

        // Injeta custom tags no MDC para logs estruturados.
        // O TraceID/SpanID é injetado automaticamente pelo Micrometer Tracing.
        MDC.put("usuarioId", usuarioId);
        MDC.put("operacao", "ping");

        try {
            log.info("Requisição /ping recebida. UsuarioId={}", usuarioId);

            pingCounter.increment();

            // Em produção, o Spring Boot + Micrometer Tracing injeta automaticamente
            // o traceId nos logs. Aqui demonstramos o acesso ao MDC.
            String traceId = MDC.get("traceId"); // Populated by Micrometer Tracing quando configurado

            Map<String, String> response = Map.of(
                    "status", "UP",
                    "timestamp", Instant.now().toString(),
                    "usuarioId", usuarioId,
                    "traceId", traceId != null ? traceId : "tracing-nao-configurado",
                    "mensagem", "Observabilidade operacional. Verifique /actuator/metrics para métricas customizadas.");

            log.info("Resposta /ping enviada. Métricas incrementadas.");
            return ResponseEntity.ok(response);

        } finally {
            MDC.remove("usuarioId");
            MDC.remove("operacao");
        }
    }

    @GetMapping("/metricas-info")
    public ResponseEntity<Map<String, String>> metricasInfo() {
        MDC.put("operacao", "metricas-info");

        try {
            log.info("Consulta de informações de métricas.");

            return ResponseEntity.ok(Map.of(
                    "endpoint_metricas", "/actuator/metrics",
                    "endpoint_prometheus", "/actuator/prometheus",
                    "metrica_customizada", "observabilidade.ping.total",
                    "como_consultar", "GET /actuator/metrics/observabilidade.ping.total",
                    "mdc_fields", "usuarioId, operacao, traceId, spanId"));
        } finally {
            MDC.remove("operacao");
        }
    }
}
