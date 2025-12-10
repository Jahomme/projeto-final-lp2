# 📚 Library API - Projeto da Final Disciplina: Linguagem de Programação 2 - T05

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3.4-brightgreen?style=for-the-badge&logo=spring)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue?style=for-the-badge&logo=postgresql)
![Docker](https://img.shields.io/badge/Docker-Available-2496ED?style=for-the-badge&logo=docker)

Uma API REST completa para gerenciamento de bibliotecas, permitindo controle de livros, autores e usuários. O projeto utiliza práticas modernas de desenvolvimento como **OAuth2**, **Flyway Migrations**, **MapStruct** e arquitetura em camadas.


---

## Integrantes do grupo:

- GUILHERME HIGINO DE ARAÚJO SILVA 
- JADILSON IGOR DE CAMPOS LOPES
- JUSTO FERNANDES DE OLIVEIRA NETO
- MAURÍCIO COSTA PIRES

---

## 🚀 Tecnologias Utilizadas

* **Java 21** (LTS)
* **Spring Boot 3** (Web, Data JPA, Validation, Security, OAuth2)
* **Banco de Dados:** PostgreSQL
* **Migrações:** Flyway
* **Mapeamento de Objetos:** MapStruct
* **Redução de Boilerplate:** Lombok
* **Documentação:** SpringDoc OpenAPI (Swagger)

---

## 🛠️ Pré-requisitos

Antes de começar, certifique-se de ter instalado em sua máquina:

1.  [Java JDK 21](https://adoptium.net/)
2.  [Docker & Docker Compose](https://www.docker.com/)
3.  [Maven](https://maven.apache.org/) (Opcional se usar o wrapper `./mvnw`)
4.  **IDE:** IntelliJ IDEA ou VS Code (com Plugin do Lombok ativo)

---

## 🐳 Subindo o Ambiente (Banco de Dados)

O projeto utiliza Docker para facilitar a configuração do banco de dados.

1.  Abra o terminal na raiz do projeto.
2.  Execute o comando para subir o container do PostgreSQL:

```bash
docker compose up -d
```
---

## 🌱 Seed Automático no banco de dados

O projeto possui a configuração para gerar um seed automático de dados para fazer testes iniciais. 
Dentre eles são criados livros, autores e usuários base para testar o sistema.

---

## ⚙️ Autenticação

O projeto possui configurado o Spring Security, utilizando de forma mista o basic auth e oauth2. 
Para iniciar os testes, de forma rápida, basta utilizar os logins 

```bash
"gerente" ou "operador"
```
no basic 
auth, com a senha (igual para ambos) 
```bash
"12345678"
``` 
Caso deseje testar o oauth2, basta criar um client
e gerar um token de autenticação.