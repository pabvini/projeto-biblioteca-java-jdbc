package org.example.atributes;

import java.time.Year;

public class AnoPublicacao {
    private final int anoPublicacao;

    public AnoPublicacao(int anoPublicacao) {
        if (anoPublicacao < 0){
            throw new IllegalArgumentException("O ano de publicação não pode ser negativo.");
        }

        if (anoPublicacao > Year.now().getValue()){
            throw new IllegalArgumentException("O ano de publicação não pode ser no futuro.");
        }

        this.anoPublicacao = anoPublicacao;
    }

    public int getAno(){
        return this.anoPublicacao;
    }

    @Override
    public String toString(){
        return String.valueOf(this.anoPublicacao);
    }
}
