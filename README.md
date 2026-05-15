# 🎬 Movie Catalog API

Esse projeto foi desenvolvido como forma de praticar meus conhecimentos em Java e Spring Boot, criando uma API REST simples para cadastro e gerenciamento de filmes.

O objetivo principal foi treinar a estruturação de uma aplicação back-end utilizando boas práticas como separação em camadas (Controller, Service, Repository e Model), integração com banco de dados e criação de endpoints.

---

# 🚀 Tecnologias Utilizadas

* Java 17
* Spring Boot
* Spring Web
* Spring Data JPA
* MySQL
* Maven
* Lombok

---

# 📌 Funcionalidades

✅ Cadastro de filmes
✅ Listagem de filmes cadastrados
✅ Integração com banco MySQL
✅ API REST utilizando Spring Boot
✅ Organização do projeto em camadas

---

# 📂 Estrutura do Projeto

```bash
src/main/java/com/filmesonline/filmesonline
│
├── controller
├── model
├── repository
├── service
└── FilmesonlineApplication.java
```

---

# ⚙️ Como Executar o Projeto

## 1. Clonar o repositório

```bash
git clone https://github.com/Ptrick-de/Movie-catalog-api.git
```

---

## 2. Abrir o projeto

Abra o projeto no IntelliJ IDEA.

---

## 3. Configurar o banco de dados

No arquivo:

```bash
src/main/resources/application.properties
```

configure suas informações do MySQL:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/seu_banco
spring.datasource.username=root
spring.datasource.password=sua_senha
```

---

## 4. Executar o projeto

Você pode rodar diretamente pela classe:

```bash
FilmesonlineApplication.java
```

ou pelo terminal:

```bash
mvnw.cmd spring-boot:run
```

---

# 📡 Endpoints

## 🔹 Listar filmes

```http
GET /filmes
```

---

## 🔹 Cadastrar filme

```http
POST /filmes
```

### Exemplo JSON

```json
{
  "nome": "Batman",
  "descricao": "Filme do Batman",
  "genero": "Ação",
  "duracao": 140
}
```

---

# 🛠️ Melhorias Futuras

* Atualização de filmes
* Exclusão de filmes
* Swagger
* JWT
* Docker
* Paginação

---

# 👨‍💻 Autor

Patrick Oliveira

GitHub:
[https://github.com/Ptrick-de](https://github.com/Ptrick-de)
