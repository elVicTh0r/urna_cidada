# Modelagem
```mermaid
classDiagram
Candidato <|-- Vereador
Candidato <|-- Prefeito
Repositorio <|.. Memoria
Repositorio <|.. FirestoreRepositorio
UrnaService --> Repositorio
UrnaService --> Candidato
UrnaService --> Voto
UrnaView --> UrnaService
```
Encapsulamento: campos privados; abstração: Candidato e Repositorio; herança: Vereador e Prefeito; polimorfismo: cargo() e implementações do repositório.

## Casos de uso
Eleitor simulado: consultar candidatos, digitar número, corrigir, votar em branco, confirmar vereador e prefeito. Facilitador: iniciar novo eleitor, consultar apuração. Fluxo alternativo: número inexistente gera voto nulo; falha de persistência permite repetir gravação.

## Dados
Coleção `votos`: documento com ID opaco, cargo (string), numero (string, vazio para branco), tipo (VALIDO, NULO, BRANCO). Dois votos gravados em lote. Não há cadastro de eleitor. IDs derivados de uma sessão aleatória permitem repetição idempotente; não se trata de sistema eleitoral seguro.
