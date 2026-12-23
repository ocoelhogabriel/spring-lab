package com.ocoelhogabriel.springlab.biblioteca.s10_observability.infra.config;

import org.springframework.context.annotation.Configuration;

/**
 * Configuração de Observabilidade.
 * <p>
 * O Spring Boot 4.x auto-configura o Micrometer Tracing quando as dependências
 * estão presentes no classpath. Esta classe existe para fins de documentação
 * e extensão futura (ex: registrar MeterBinders customizados).
 * <p>
 * Configurações principais residem no application.yaml:
 * - management.tracing.sampling.probability: 1.0 (100% sampling em dev)
 * - management.endpoints.web.exposure.include: "*"
 * - logging.pattern.level: com traceId e spanId
 */
@Configuration
public class ObservabilidadeConfig {
    // Auto-configuração do Spring Boot pela presença de:
    // - micrometer-registry-prometheus (métricas)
    // - spring-boot-starter-actuator (endpoints de gestão)
    // - logback (logs estruturados via MDC)
}
