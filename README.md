# 🔐 Login Crypto - Java

Sistema de autenticação em Java utilizando BCrypt para criptografia de senhas.

## 🚀 Tecnologias utilizadas

- Java 17
- Maven
- BCrypt
- JUnit

## 📌 Funcionalidades

- Cadastro de usuário com validação
- Senha criptografada com BCrypt
- Login com verificação segura
- Testes unitários
- Estrutura em camadas (Model, Repository, Service)

## 🔒 Regras de validação

Username:
- 3 a 20 caracteres
- Apenas letras minúsculas, números, ponto e underscore
- Não permite duplicidade

Senha:
- Mínimo 8 caracteres
- Deve conter pelo menos 1 letra e 1 número

## ▶️ Como executar

```bash
mvn clean package
mvn exec:java -Dexec.mainClass="com.login.App"