# Projeto Biblioteca com Java e JDBC

Um sistema simples de gerenciamento de biblioteca desenvolvido para demonstrar os conceitos de persistência de dados com Java puro e JDBC, conectando a um banco de dados PostgreSQL.

Este projeto implementa as operações de CRUD (Create, Read, Update, Delete) para a entidade "Livro".

## Tecnologias Utilizadas

*   **Linguagem:** Java 21
*   **Gerenciador de Dependências:** Maven
*   **Banco de Dados:** PostgreSQL
*   **Driver de Conexão:** JDBC do PostgreSQL
*   **IDE:** IntelliJ IDEA

## Funcionalidades

*   Salvar novos livros no banco de dados.
*   Atualizar informações de livros existentes.
*   Deletar livros pelo ID.
*   Buscar um livro específico pelo seu ID.
*   Listar todos os livros cadastrados.

## Como Executar

1.  Clone este repositório.
2.  Configure um banco de dados PostgreSQL e crie as tabelas usando o script SQL encontrado no projeto (você pode adicionar o script aqui).
3.  Atualize as credenciais do banco de dados na classe `DatabaseConnection.java`.
4.  Execute a classe principal `BibliotecaApp.java` para ver as operações do CRUD em ação.
