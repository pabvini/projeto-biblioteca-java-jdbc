package org.example.livro.repository;

import org.example.livro.Livro;

import java.util.List;
import java.util.Optional;

public interface LivroDAO {

    public Livro salvar(Livro livro);
    public void atualizar(Livro livro);
    public void deletar(long id);
    Optional buscarPorId(long id);
    List<Livro> buscarTodos();

}
