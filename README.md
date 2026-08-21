# 🎵 Music App API — Gestão Musical e Perfis

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.3.2-brightgreen?style=for-the-badge&logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue?style=for-the-badge&logo=postgresql)
![OpenAPI/Swagger](https://img.shields.io/badge/OpenAPI-Swagger-green?style=for-the-badge&logo=openapiinitiative)

API RESTful para gerenciamento completo de acervo musical, artistas, playlists e perfis de usuários. O projeto foi desenvolvido utilizando o ecossistema moderno do **Java 21** e **Spring Boot 3**, aplicando validações consistentes, tratamento global de exceções, persistência relacional e documentação iterativa com Swagger/OpenAPI.

---

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java 21
* **Framework:** Spring Boot 3.3.2
* **Web:** Spring Web (MVC)
* **Persistência de Dados:** Spring Data JPA / Hibernate
* **Banco de Dados:** PostgreSQL (Produção/Desenvolvimento)
* **Validação:** Bean Validation (`spring-boot-starter-validation`)
* **Documentação interativa:** OpenAPI 3 / Swagger UI (`springdoc-openapi-starter-webmvc-ui`)
* **Gerenciador de Build:** Apache Maven
* **Dev Tools:** Spring Boot DevTools

---

## 📂 Estrutura da Aplicação

A arquitetura do projeto segue a divisão em camadas convencionada do Spring Boot, garantindo separação clara de responsabilidades:

```text
projeto-individual/
├── src/
│   ├── main/
│   │   ├── java/org/serratec/projeto_individual/
│   │   │   ├── config/              # Configurações globais (OpenAPI/Swagger)
│   │   │   │   └── OpenApiConfig.java
│   │   │   ├── controller/          # Camada REST (Endpoints HTTP)
│   │   │   │   ├── ArtistaController.java
│   │   │   │   ├── MusicaController.java
│   │   │   │   ├── PerfilController.java
│   │   │   │   ├── PlaylistController.java
│   │   │   │   └── UsuarioController.java
│   │   │   ├── entity/              # Entidades JPA (Mapeamento de Domínio)
│   │   │   │   ├── Artista.java
│   │   │   │   ├── Musica.java
│   │   │   │   ├── Perfil.java
│   │   │   │   ├── Playlist.java
│   │   │   │   └── Usuario.java
│   │   │   ├── enums/               # Enumeradores de apoio
│   │   │   │   └── Genero.java
│   │   │   ├── exception/           # Tratamento Global de Erros & Exceções
│   │   │   │   ├── ControllerExceptionHandler.java
│   │   │   │   └── ErroResposta.java
│   │   │
