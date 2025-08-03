package org.example.livro;

import org.example.atributes.AnoPublicacao;
import org.example.atributes.Nome;
import org.example.atributes.Titulo;


public class Livro {
    private Long id;
    private Nome autor;
    private Titulo titulo;
    private AnoPublicacao anoPublicacao;


    public Livro(Nome autor, Titulo titulo, AnoPublicacao anoPublicacao) {
        this.autor = autor;
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
    }

    public Livro(Long id, Nome autor, Titulo titulo, AnoPublicacao anoPublicacao) {
        this.id = id;
        this.autor = autor;
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
    }

    @Override
    public String toString() {
        return "Dados do livro:" +
                "\nId: "+id+
                "\nAutor: " + autor +
                "\nTitulo: " + titulo +
                "\nAno de Publicacao: " + anoPublicacao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Nome getAutor() {
        return autor;
    }

    public void setAutor(Nome autor) {
        this.autor = autor;
    }

    public Titulo getTitulo() {
        return titulo;
    }

    public void setTitulo(Titulo titulo) {
        this.titulo = titulo;
    }

    public AnoPublicacao getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(AnoPublicacao anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }
}
