# Módulo s11_kubernetes_jkube

## 1. O Conceito: Eclipse JKube

O [Eclipse JKube](https://eclipse.dev/jkube/) é uma coleção de plugins Maven (e Gradle) que simplifica a implantação de aplicações Java em ambientes Cloud e Container (Kubernetes, OpenShift e **Docker puro**).

Ele atua como a ponte final entre o código fonte de um desenvolvedor Java e as operações de infraestrutura. Ele possui dois plugins principais focados em desenvolvedores:

- **`kubernetes-maven-plugin` (k8s)**: Cria imagens Docker e gera e aplica manifestos YAML pro cluster Kubernetes.
- **`docker-maven-plugin` (docker)**: Gerencia o ciclo de vida puro do Docker (build, start, push, logs), ideal para ambientes de desenvolvimento local sem Kubernetes.

Ambos trabalham com "Zero-Config" — eles inspecionam que o projeto usa Spring Boot e deduzem sozinhos como criar o Dockerfile e os YAMLs.

## 2. Implementação no `spring-lab`

### 2.1 Adição no `pom.xml`

Injetamos na sessão `<plugins>` os dois plugins paralelos do JKube (versão 1.16.x).

### 2.2 Fragments de Customização (Opcional)

Você notará que existe um diretório `src/main/jkube/`. O JKube (k8s) combina partes geradas por ele com os "fragments" que deixamos aqui. Exemplo:

```yaml
# Exemplo que está em src/main/jkube/deployment.yml
spec:
  replicas: 2
```

## 3. Como Usar (Comandos Práticos)

A beleza do JKube é acelerar o inner-loop do desenvolvedor. Escolha o plugin dependendo se você quer rodar no Docker ou no Kubernetes local (Minikube/Kind).

### 3.1 🐳 Para Docker Puro (`docker-maven-plugin`)

Se você quer testar a aplicação empacotada em container na sua máquina local de forma fácil:

```bash
# Constrói a imagem Docker da aplicação (gera algo como ocoelhogabriel/spring-lab:latest)
mvn docker:build

# Sobe o container localmente em background (como um docker run -d)
mvn docker:start

# Derruba o container e apaga-o
mvn docker:stop
```

### 3.2 ☸️ Para Kubernetes (`kubernetes-maven-plugin`)

Se você quer simular em cluster ou ver os YAMLs Cloud-Native:

```bash
# Gera os manifestos em target/classes/META-INF/jkube/kubernetes.yml
mvn clean package k8s:resource -DskipTests

# Faz build da imagem Docker E dos manifestos
mvn k8s:build

# Aplica / Implanta DIRETAMENTE no cluster k8s ativo na sua máquina
mvn k8s:apply

# Deleta todos os recursos (rollback/limpeza)
mvn k8s:undeploy
```

## 4. Trade-offs

| Aspecto            | Com JKube                                                 | Sem JKube (Dockerfile / Helm puro)           |
| ------------------ | --------------------------------------------------------- | -------------------------------------------- |
| Implantação p/ Dev | ✅ Automática, `mvn docker:start` ou `mvn k8s:apply`      | ❌ Processo manual em múltiplas etapas       |
| Manutenção         | ✅ Zero YAMLs ou Dockerfiles criados à mão. Min. overhead | ❌ Manter dezenas de linhas de YAML estático |
| Flexibilidade      | ⚠️ Fica engessado para personalizações fora do escopo     | ✅ Total controle (GitOps puro como ArgoCD)  |

> **Best Practice**: JKube é **fenomenal** no fluxo de desenvolvimento interno do desenvolvedor (inner loop dev), facilitando testes locais ou namespaces de dev. Para ambientes corporativos Produtivos com GitOps (FluxCD, ArgoCD), geralmente apenas utilizamos a fase de _Build_ da imagem, ou usamos o output do `k8s:resource` como artefato base de um Kustomize/Helm.
