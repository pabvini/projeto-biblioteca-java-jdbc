package org.example.membro;

import org.example.atributes.*;

import java.util.Random;

public class Membro {
    private final Nome nome;
    private final int numeroDaMatricula;

    public Membro(Nome nome){
        this.numeroDaMatricula = new Random().nextInt(100000);
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Membro:" +
                "\nNome: " + nome +
                "\nNumero da Matricula: " + numeroDaMatricula;
    }

    public Nome getNome() {
        return nome;
    }

    public int getNumeroDaMatricula() {
        return numeroDaMatricula;
    }
}
