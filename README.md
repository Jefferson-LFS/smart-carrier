# Smart Carrier - Envio Inteligente de Lista de Tarefas por E-mail

<div align="center">
  <img src="https://img.shields.io/badge/Java-21-blue.svg" alt="Java 21"/>
  <img src="https://img.shields.io/badge/Maven-3.9+-blue.svg" alt="Maven"/>
  <img src="https://img.shields.io/badge/License-MIT-green" alt="License"/>
  <img src="https://img.shields.io/github/stars/jeffersonlfs/smart-carrier?style=social" alt="Stars"/>
</div>

<br/>

**Smart Carrier** é uma ferramenta leve e prática para montar sua lista de tarefas no terminal e enviá-la automaticamente por e-mail com formatação bonita.  
Ideal para quem gosta de fechar o dia enviando o “resumo do dia” para si mesmo ou para a equipe.

## Funcionalidades

- Digite suas tarefas linha a linha
- Digite apenas `x` para encerrar e enviar
- E-mail enviado automaticamente via Gmail (usando Senha de App)
- Lista formatada com marcadores

## Tecnologias

- Java 21
- Jakarta Mail 2.0.1
- Maven

## Pré-requisitos

- JDK 21
- Conta Gmail com **Senha de App** ativada (obrigatório em 2025)

Como gerar a Senha de App: https://myaccount.google.com/apppasswords

## Como executar

```bash
git clone https://github.com/jeffersonlfs/smart-carrier.git
cd smart-carrier
mvn clean compile
mvn exec:java
```

## Exemplo de uso

```
- Informe os dados solicitados a seguir: 

Endereço de e-mail do remetente: 
seu.email@gmail.com

Senha de App do Gmail (xxxx xxxx xxxx xxxx): 
abcd efgh ijkl mnop

Endereço de e-mail destinatário: 
eu.mesmo@gmail.com

Assunto do e-mail: 
Tarefas do dia - 12/12/2025

- Informe a lista de tarefas a ser enviada, ou digite 'x' para sair e enviar o e-mail:

Estudar Java records e sealed classes
Fazer revisão do pull request #42
Ir à academia às 19h
Comprar presente de aniversário
x

Email enviado com sucesso!
```
