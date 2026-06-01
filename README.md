# Sistema de Fila de Chamados

Trabalho 05 - Filas

Este projeto implementa um sistema de fila para chamados de TI.

## Regras

- Cada chamado possui prioridade e descrição.
- O próximo chamado atendido é sempre o de maior prioridade.
- Caso existam chamados com a mesma prioridade, prevalece a ordem de criação.
- Não foi utilizada `PriorityQueue`.

## Classes

### Chamado

Atributos:

- `prioridade:int`
- `descricao:String`

### SistemaDeChamado

Métodos:

- `adicionar(chamado: Chamado)`
- `proximo(): Chamado`
- `consultarProximo(): Chamado`
- `tamanho(): long`

## Como executar

Abra o projeto em uma IDE Java, como IntelliJ IDEA, e execute o arquivo:

```text
src/Main.java
```
