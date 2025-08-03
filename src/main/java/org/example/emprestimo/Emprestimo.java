package org.example.emprestimo;

import org.example.atributes.Data;
import org.example.livro.Livro;
import org.example.membro.Membro;

public class Emprestimo {
    private final Livro livro;
    private final Membro membro;
    private final Data dataEmprestimo;
    private final Data dataDevolucao;

    public Emprestimo(Livro livro, Membro membro, Data dataEmprestimo, Data dataDevolucao) {
        this.livro = livro;
        this.membro = membro;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
    }

    @Override
    public String toString() {
        return "Emprestimo:" +
                "\nLivro: " + livro.getTitulo() +
                "\nMembro: " + membro.getNome() +
                "\nData de Emprestimo: " + dataEmprestimo +
                "\nData de Devolução: " + dataDevolucao;
    }

    public Livro getLivro() {
        return livro;
    }

    public Membro getMembro() {
        return membro;
    }

    public Data getDataEmprestimo() {
        return dataEmprestimo;
    }

    public Data getDatadevolucao() {
        return dataDevolucao;
    }

}
