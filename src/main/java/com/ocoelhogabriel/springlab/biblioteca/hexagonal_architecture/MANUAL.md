# Tema: Hexagonal Architecture (Ports and Adapters)

Proteção do Core Domain contra agentes externos.


A pasta demonstra como o Core (Serviço) interage com Portas de Entrada (Use Cases) e Portas de Saída (Repositórios). Adaptadores DB ou Web implementam essas interfaces sem que o Domínio as conheça.
