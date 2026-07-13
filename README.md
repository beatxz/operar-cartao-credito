#  Operador de Cartão de Crédito

Sistema backend desenvolvido em **Java + Spring Boot** para gerenciamento das operações de um cartão de crédito.

O projeto está sendo desenvolvido utilizando **Arquitetura Hexagonal (Ports and Adapters)**, buscando desacoplamento entre as regras de negócio e as tecnologias utilizadas na infraestrutura.

> 🚧 Projeto em desenvolvimento.

---

## 🚀 Tecnologias

- Java 21
- Spring Boot
- Spring Data JPA
- Gradle
- PostgreSQL 
- Lombok
- MapStruct
- Arquitetura Hexagonal

---

## 📁 Estrutura do Projeto

```
src
 ├── adapters
 │   ├── in
 │   ├── out
 │   │   ├── entities
 │   │   └── repositories
 │   └── mapper
 │
 ├── application
 │   ├── domain
 │   └── services
 │
 ├── ports
 │   ├── in
 │   └── out
 │
 └── resources
```

A arquitetura foi organizada para manter o domínio independente da infraestrutura, facilitando manutenção, testes e evolução da aplicação.

---

##  Arquitetura

O projeto segue os princípios da **Arquitetura Hexagonal (Ports and Adapters)**.

```
                 Controller
                      │
                      ▼
              Port In (Use Cases)
                      │
                      ▼
             Application Service
                      │
        ┌─────────────┴─────────────┐
        ▼                           ▼
   Port Out                  Regras de Negócio
        │
        ▼
 Adapter (JPA / Banco)
        │
        ▼
   PostgreSQL
```

---

##  Funcionalidades implementadas

- Cadastro de clientes
- Consulta de clientes por CPF
- Validação de e-mail existente
- Persistência utilizando Spring Data JPA
- Conversão entre Domain e Entity utilizando MapStruct

---

## 🚧 Funcionalidades em desenvolvimento

- Emissão de cartões
- Operações de crédito
- Controle de limite
- Histórico de transações
- Tratamento de exceções
- Documentação Swagger
- Testes unitários
- Logs da aplicação

---


##  Objetivo

Este projeto está sendo desenvolvido com foco em estudos de desenvolvimento backend utilizando Java e Spring Boot, aplicando boas práticas de arquitetura de software e princípios de Clean Architecture/Hexagonal Architecture.

---

## 👩‍💻 Desenvolvedora

**Beatriz Rodrigues Martins**

- Java Backend Developer
- ADS - PUC Minas

LinkedIn:
www.linkedin.com/in/beatriz-rodrigues-086a65275

GitHub:
github.com/beatxz
