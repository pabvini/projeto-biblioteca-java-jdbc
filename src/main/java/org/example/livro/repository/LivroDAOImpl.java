package org.example.livro.repository;

import org.example.atributes.AnoPublicacao;
import org.example.atributes.Nome;
import org.example.atributes.Titulo;
import org.example.infra.database.DatabaseConnection;
import org.example.livro.Livro;


import java.util.*;
import java.sql.*;


public class LivroDAOImpl implements LivroDAO{

    @Override
    public Livro salvar(Livro livro) {
        String sql = "INSERT INTO livro (autor, titulo, ano_publicacao) VALUES(?, ?, ?)";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, livro.getAutor().toString());
            pstmt.setString(2, livro.getTitulo().toString());
            pstmt.setInt(3, livro.getAnoPublicacao().getAno());

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        livro.setId(generatedKeys.getLong(1));
                        System.out.println("Livro '" + livro.getTitulo() + "' foi salvo com sucesso. ID=" + livro.getId());
                    }
                }
            }
        } catch(SQLException e){    System.err.println("Erro ao salvar o livro no banco de dados.");
            e.printStackTrace();

        }
        return livro;
    }

    @Override
    public void atualizar(Livro livro) {
        String sql = "UPDATE livro SET titulo = ?, autor = ?, ano_publicacao = ? WHERE id = ?;";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, livro.getTitulo().toString());
            pstmt.setString(2, livro.getAutor().toString());
            pstmt.setInt(3, livro.getAnoPublicacao().getAno());
            pstmt.setLong(4, livro.getId());

            pstmt.executeUpdate();
            System.out.println("Livro "+livro.getTitulo()+" foi atualizado com sucesso no banco de dados.");

        } catch(SQLException e){
            System.err.println("Erro ao atualizar o livro no banco de dados.");
            e.printStackTrace();
        }
    }

    @Override
    public void deletar(long id) {
        String sql = "DELETE FROM livro WHERE id = ?;";
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, id);

            pstmt.executeUpdate();
            System.out.println("O livro foi deletado com sucesso no banco de dados.");

        } catch(SQLException e){
            System.err.println("Erro ao deletar o livro no banco de dados.");
            e.printStackTrace();
        }
    }

    @Override
    public Optional<Livro> buscarPorId(long id) {
        String sql = "SELECT id, titulo, autor, ano_publicacao FROM livro WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    long livroId = rs.getLong("id");
                    String tituloStr = rs.getString("titulo");
                    String autorStr = rs.getString("autor");
                    int ano = rs.getInt("ano_publicacao");

                    Titulo tituloObj = new Titulo(tituloStr);
                    Nome autorObj = new Nome(autorStr);
                    AnoPublicacao anoObj = new AnoPublicacao(ano);

                    Livro livro = new Livro(livroId, autorObj, tituloObj, anoObj);

                    return Optional.of(livro);
                }
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar o livro por ID.");
            e.printStackTrace();
        }
        return Optional.empty();

    }

    @Override
    public List<Livro> buscarTodos() {
        String sql = "SELECT id, titulo, autor, ano_publicacao FROM livro";
        List<Livro> livros = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                long id = rs.getLong("id");
                String tituloStr = rs.getString("titulo");
                String autorStr = rs.getString("autor");
                int ano = rs.getInt("ano_publicacao");

                Titulo tituloObj = new Titulo(tituloStr);
                Nome autorObj = new Nome(autorStr);
                AnoPublicacao anoObj = new AnoPublicacao(ano);

                Livro livro = new Livro(id, autorObj, tituloObj, anoObj);

                livros.add(livro);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar os livros.");
            e.printStackTrace();
        }

        return livros;
    }
}

