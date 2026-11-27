# Urna Cidadã

## Sobre o projeto

O projeto Urna Cidadã foi desenvolvido como atividade de extensão da disciplina de Programação Orientada a Objetos, do curso de Análise e Desenvolvimento de Sistemas da UNIJORGE.

O objetivo é simular o funcionamento de uma urna eletrônica, contribuindo para a educação eleitoral e a conscientização sobre a desinformação.

O sistema possui finalidade exclusivamente educativa e utiliza candidatos fictícios, sem qualquer vínculo político ou partidário.

## Tecnologias utilizadas

- Java
- Java Swing
- Maven
- Firebase Cloud Firestore
- Git e GitHub

## Funcionalidades

- Simulação de votação para vereador e prefeito;
- Consulta de candidatos;
- Confirmação e correção de votos;
- Votos brancos e nulos;
- Registro de votos no Firebase;
- Apuração dos resultados;
- Reinício da votação para um novo eleitor.

## Programação Orientada a Objetos

Durante o desenvolvimento, foram utilizados os quatro pilares da programação orientada a objetos:

- Abstração;
- Encapsulamento;
- Herança;
- Polimorfismo.

## Como executar

Para executar o projeto, é necessário possuir o Java e o Maven instalados.

No terminal, execute:

```bash
mvn compile exec:java
```

Por padrão, o sistema armazena os votos temporariamente em memória.

## Integração com Firebase

O sistema também permite armazenar os votos no Cloud Firestore.

Para utilizar essa funcionalidade, é necessário configurar as credenciais de um projeto Firebase.

No PowerShell:

```powershell
$env:GOOGLE_APPLICATION_CREDENTIALS = "C:\segredos\firebase.json"
mvn compile exec:java '-Dexec.args=--firebase'
```

O caminho deve corresponder ao arquivo de credenciais do Firebase, que não deve ser incluído no repositório.

## Testes

Foram realizados testes de funcionamento da interface, votação, apuração e armazenamento dos registros no Firebase.

## Documentação

A pasta `docs` contém a documentação acadêmica, a modelagem do sistema, o material educativo e o questionário proposto para a atividade de extensão.

## Autor

- **Gabriel Victor Muniz dos Santos Campos**
- **Tiago Aragão Barros**
- **Rafael dos Santos Nascimento**
- **Gustavo Gonçalves Carvalho**
- **Eduardo fontes dos Santos**
- **Jessy Kelly Ribeiro Bacelar**


- Instituição: UNIJORGE
- Curso: Análise e Desenvolvimento de Sistemas
- Disciplina: Programação Orientada a Objetos
- Ano: 2026
