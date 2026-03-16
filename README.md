# 📋 Spring Contatos

> API REST de gerenciamento de contatos construída com **Spring Boot**.

---

## 🗂️ Sobre

O **Spring Contatos** é uma aplicação back-end desenvolvida com **Spring Boot** para gerenciar contatos via API REST, aplicando boas práticas de desenvolvimento como separação em camadas, injeção de dependências e persistência com banco de dados relacional.

---

## ✨ Funcionalidades

- ➕ Cadastrar novo contato
- 📋 Listar todos os contatos
- 🔍 Buscar contato por ID
- ✏️ Atualizar dados de um contato
- 🗑️ Remover contato
- 🗄️ Persistência com banco de dados

---

## 🛠️ Tecnologias utilizadas

| Tecnologia | Função |
|---|---|
| ☕ Java | Linguagem principal |
| 🍃 Spring Boot | Framework back-end |
| 🗄️ Spring Data JPA | Persistência e ORM |
| 🐬 MySQL | Banco de dados |
| 📦 Maven | Gerenciador de dependências |

---

## ⚙️ Pré-requisitos

- ☕ Java JDK 17+
- 📦 Apache Maven
- 🐬 MySQL Server

---

## 🚀 Como executar

```bash
# Clone o repositório
git clone https://github.com/Vinizapella/Spring-Contatos.git

# Acesse a pasta
cd Spring-Contatos

# Configure o banco de dados em src/main/resources/application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/spring_contatos
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

# Execute o projeto
mvn spring-boot:run
```

---

## 🌐 Endpoints

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/contatos` | Lista todos os contatos |
| `GET` | `/contatos/{id}` | Busca contato por ID |
| `POST` | `/contatos` | Cadastra novo contato |
| `PUT` | `/contatos/{id}` | Atualiza um contato |
| `DELETE` | `/contatos/{id}` | Remove um contato |

---

## 📁 Estrutura

```
📦 Spring-Contatos
 ┣ 📂 src
 ┃ ┗ 📂 main
 ┃   ┣ 📂 java
 ┃   ┃ ┣ 📂 controller
 ┃   ┃ ┣ 📂 service
 ┃   ┃ ┣ 📂 repository
 ┃   ┃ ┗ 📂 model
 ┃   ┗ 📂 resources
 ┃     ┗ 📄 application.properties
 ┣ 📄 pom.xml
 ┗ 📄 README.md
```

---

## 👤 Autor

Feito com 🖤 por **Vinizapella** — projeto concluído para fins acadêmicos.

---

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Spring%20Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white" />
  <img src="https://img.shields.io/badge/MySQL-4479A1?style=flat-square&logo=mysql&logoColor=white" />
  <img src="https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white" />
  <img src="https://img.shields.io/badge/REST%20API-✔-brightgreen?style=flat-square" />
  <img src="https://img.shields.io/badge/status-concluído-brightgreen?style=flat-square" />
</p>
