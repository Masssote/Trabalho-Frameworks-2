# Projeto Music App

Este é o **README.md** do projeto, contendo as instruções de execução, tecnologias utilizadas e espaços para preenchimento de informações adicionais.

---

## Integrantes do Grupo

Preencha abaixo os nomes dos membros do grupo:

* João Pedro Lopes Massote
* Pedro Henrique de Oliveira Faria 

---

## Tecnologias Utilizadas

### **Backend (Spring Boot)**

O backend deste projeto foi desenvolvido utilizando **Spring Boot** com integração ao banco de dados **PostgreSQL**.

### **Ferramentas**

* **Postman** para realizar testes de requisições HTTP.
* **PostgreSQL** como banco de dados.
* **Spring Boot** para criação da API REST.

---

## Configurações do Backend

Abaixo está a configuração utilizada no arquivo `application.yml`:

```yaml
spring:
  application:
    name: demo

  datasource:
    url: jdbc:postgresql://framefinal2-vendas-frame2.c.aivencloud.com:18671/defaultdb?sslmode=require
    username: avnadmin
    password: AVNSQJxxDMYQuC9SKTqvtF

  jpa:
    hibernate:
      ddl-auto: update
```

### Endpoint principal utilizado

* `http://localhost:8080/artist`

Este endpoint permite interação com os dados dos artistas (GET, POST, PUT, DELETE).

---

## Frontend (React)

O frontend foi criado utilizando **React**.

### Comandos utilizados no desenvolvimento

```bash
npx create-react-app music-front
npm install react-router-dom
npm start
```

O projeto iniciará na porta padrão do React:

```
http://localhost:3000
```

---

## 📁 Estrutura geral do projeto

Você pode adaptar conforme sua necessidade:

```
/music-app
  ├── backend
  │    ├── src/main/java/com/example/demo
  │    ├── src/main/resources/application.yml
  │    └── pom.xml
  │
  └── frontend
       ├── src
       ├── public
       └── package.json
```

---

## Como executar o projeto completo

### 1️⃣ Backend

```bash
mvn spring-boot:run
```

Backend disponível em:

```
http://localhost:8080
```

### 2️⃣ Frontend

```bash
cd music-front
npm start
```

Frontend disponível em:

```
http://localhost:3000
```

---

## Observações

* Certifique-se de que o PostgreSQL e o Spring Boot conseguem se comunicar.
* Caso ocorra erro de conexão, revise URL, usuário, senha e porta.
* O Postman deve ser utilizado para testar os endpoints e validar as respostas.

---

