package org.example;

import org.example.atributes.*;
import org.example.livro.*;
import org.example.livro.repository.LivroDAOImpl;

import java.util.Optional;


public class BibliotecaApp {
    public static void main(String[] args) {
        try {

            LivroDAOImpl livroImpl = new LivroDAOImpl();
            // livro1
            Livro livroCleanCode = new Livro(
                    new Nome("Pablo"),
                    new Titulo("Código Limpo"),
                    new AnoPublicacao(2009)
            );

            // livro2
            Livro livroPragmatico = new Livro(
                    new Nome("Andrew Hunt"),
                    new Titulo("O Programador Pragmático"),
                    new AnoPublicacao(1999)
            );

            // livro3
            Livro livroRefatoracao = new Livro(
                    new Nome("Martin Fowler"),
                    new Titulo("Refatoração"),
                    new AnoPublicacao(1999)
            );

            // salvando no banco de dados
            livroImpl.salvar(livroCleanCode);
            livroImpl.salvar(livroPragmatico);
            livroImpl.salvar(livroRefatoracao);

            // lendo antes da atualização
            System.out.println(livroImpl.buscarTodos());

            // atualizando
            Optional<Livro> livroParaAtualizarOpt = livroImpl.buscarPorId(1L);

            if (livroParaAtualizarOpt.isPresent()) {
                Livro livroParaAtualizar = livroParaAtualizarOpt.get();

                Nome novoAutor = new Nome("Robert C. Martin");
                livroParaAtualizar.setAutor(novoAutor);

                livroImpl.atualizar(livroParaAtualizar);

                System.out.println("Autor do livro 1 atualizado para 'Robert C. Martin'");
            } else {
                System.out.println("O livro não foi encontrado para atualizar.");
            }

            // lendo depois da atualização
            System.out.println(livroImpl.buscarTodos());


            // deletando
            livroImpl.deletar(2L);

            // lendo depois de deletar
            System.out.println(livroImpl.buscarTodos());

            System.out.println("\nFIM.");

        } catch (IllegalArgumentException e){
            System.out.println("Erro: "+e.getMessage());
        }
    }
}