# Atividade - Refatoração com SOLID

Aplicação Java simples, sem Spring Boot e sem frameworks externos.

## Objetivo

O código inicial compila e executa, mas possui problemas intencionais de design:

- `PedidoService` concentra cálculo de desconto, fechamento do pedido e envio de notificação.
- A regra de desconto está fixa em `if/else`.
- `PedidoService` depende diretamente de `EmailService`.

## Tarefa dos alunos

Refatorar o código aplicando pelo menos duas das três recomendações:

1. SRP - separar responsabilidades concentradas em `PedidoService`.
2. OCP - permitir novos tipos de desconto sem alterar a lógica principal.
3. DIP - fazer `PedidoService` depender de abstrações, não de classes concretas.

## Como compilar e executar pelo terminal

Na raiz do projeto:

```bash
javac -d out src/br/edu/solid/*.java
java -cp out br.edu.solid.Application
```
