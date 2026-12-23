# Módulo s09_async_messaging

## 1. O Conceito: Event-Driven Architecture e Desacoplamento Temporal

Em arquiteturas tradicionais (síncronas), o módulo A chama diretamente o módulo B. Se B estiver fora do ar, A também falha. O **Event-Driven Architecture (EDA)** introduz um intermediário (Message Broker — RabbitMQ, Kafka, SQS) que desacopla produtor e consumidor **no tempo e no espaço**.

O produtor publica um evento e segue em frente. O consumidor processa quando puder. Nem precisam existir simultaneamente.

## 2. O Problema que Resolve

Quando um empréstimo de livro é realizado, precisamos enviar um e-mail de confirmação. Se o serviço de e-mail estiver lento ou fora do ar, o empréstimo **não deve falhar**. A comunicação assíncrona via mensageria resolve isso: o empréstimo é registrado imediatamente, e a notificação é processada eventualmente.

## 3. Arquitetura Implementada

```
┌─────────────────────┐       ┌───────────────┐       ┌─────────────────────────┐
│  EmprestimoService  │──────►│  RabbitMQ     │──────►│ EmailNotificationListener│
│  (Domínio Puro)     │       │  (Exchange)   │       │ (Simula envio de email)  │
│                     │       │               │       │                          │
│  usa:               │       │  Routing Key: │       │ @RabbitListener           │
│  EventPublisherPort │       │  emprestimo.  │       │                          │
│  (interface)        │       │  realizado    │       └─────────────────────────┘
└─────────────────────┘       └───────────────┘
```

- **Porta de Saída** (`EventPublisherPort`): Interface de domínio puro. O serviço não conhece RabbitMQ.
- **Adaptador** (`RabbitEventPublisherAdapter`): Implementa a porta usando `RabbitTemplate`. Captura `AmqpException` para não derrubar o fluxo principal (design resiliente).
- **Listener** (`EmailNotificationListener`): `@RabbitListener` que consome da fila e simula envio de e-mail.

## 4. Como Testar

### Testes Unitários (sem RabbitMQ, sem Spring)

```bash
mvn test -Dtest=EmprestimoServiceTest
```

Usa um stub in-memory (`List::add`) como implementação da porta para capturar eventos publicados.

### Execução Integrada (com RabbitMQ local via Docker)

```bash
docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management
mvn spring-boot:run
```

## 5. Trade-offs

| Aspecto        | Síncrono                      | Event-Driven                      |
| -------------- | ----------------------------- | --------------------------------- |
| Consistência   | Forte (ACID)                  | Eventual                          |
| Acoplamento    | Forte (A depende de B)        | Fraco (A depende do broker)       |
| Debugabilidade | ✅ Fácil (stack trace linear) | ❌ Difícil (eventos assíncronos)  |
| Resiliência    | ❌ Falha em cascata           | ✅ Falha isolada                  |
| Complexidade   | Baixa                         | Alta (DLQ, retries, idempotência) |

**Como o Tracing resolve o problema de debug:** O módulo `s10_observability` gera um TraceID que propaga automaticamente do endpoint REST para o listener RabbitMQ, permitindo rastrear o fluxo completo de uma requisição distribuída.
