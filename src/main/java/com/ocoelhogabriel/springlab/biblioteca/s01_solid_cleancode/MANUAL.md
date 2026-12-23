# Módulo s01_solid_cleancode

## 1. SOLID — Os 5 Princípios

### SRP — Single Responsibility Principle

**Cada classe deve ter apenas uma razão para mudar.**

- 📁 `SrpExemplo.java`: Anti-pattern (`LivroGodClass` misturando validação, persistência e formatação) vs. padrão (classes focadas: `Livro`, `LivroRepository`, `LivroFormatter`).

### OCP — Open/Closed Principle

**Aberto para extensão, fechado para modificação.**

- 📁 `OcpExemplo.java`: Anti-pattern (`switch/case` por tipo de membro) vs. padrão (interface `RegraDesconto` + polimorfismo). Para adicionar um novo tipo de desconto, basta criar uma nova classe — sem tocar no código existente.

### LSP — Liskov Substitution Principle

**Classes derivadas devem poder substituir suas classes base sem quebrar o comportamento.**

- 📁 `LspExemplo.java`: Anti-pattern (`ContaGratuita` herdando `Conta` e estourando `UnsupportedOperationException` ao ser cobrada) vs. padrão (hierarquia correta com `ContaCobravel` e `ContaBase`). O código cliente nunca é pego de surpresa.

### ISP — Interface Segregation Principle

**Clientes não devem ser forçados a depender de interfaces que não usam.**

- 📁 `IspExemplo.java`: Anti-pattern (Interface "Gorda" `ItemBiblioteca` forçando EBook a ter o método `imprimir`) vs. padrão (Interfaces granulares como `Imprimivel`, `Audivel` e `Baixavel`).

### DIP — Dependency Inversion Principle

**Dependa de abstrações, não de implementações concretas.**

- 📁 `DipExemplo.java`: Anti-pattern (`new ServicoEmailSmtp()` hardcoded) vs. padrão (interface `CanalNotificacao` injetada via construtor). Permite trocar o canal de notificação (Email → SMS → Push) sem alterar a classe de serviço. O exemplo `NotificadorMultiCanal` mostra como injetar um `Map` de implementações para seleção dinâmica.

## 2. Clean Code — Nomenclatura Significativa

- 📁 `NomenclaturaExemplo.java`: Anti-pattern (`getThem`, `list1`, `x`) vs. padrão (`buscarContasAtivas`, `contas`, `STATUS_ATIVO`). Nomes que revelam intenção eliminam a necessidade de comentários.

## 3. Como Testar

```bash
mvn test -Dtest=SolidExemplosTest
```

## 4. Trade-offs

| Princípio  | Benefício                     | Custo                         |
| ---------- | ----------------------------- | ----------------------------- |
| SRP        | Manutenção isolada            | Mais classes no projeto       |
| OCP        | Extensibilidade sem regressão | Abstração extra (interfaces)  |
| LSP        | Comportamento previsível      | Design de hierarquia complexo |
| ISP        | Implementações limpas         | Mais interfaces no projeto    |
| DIP        | Testabilidade (mocks/stubs)   | Indireção adicional           |
| Clean Code | Legibilidade                  | Tempo de refactoring inicial  |
