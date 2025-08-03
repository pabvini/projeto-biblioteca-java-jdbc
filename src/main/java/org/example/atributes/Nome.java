package org.example.atributes;

public class Nome {
    private final String nome;

    public Nome(String nome) {
        if (nome == null ){
            throw new IllegalArgumentException("O nome não pode ser nulo.");
        }

        if (nome.isBlank() ){
            throw new IllegalArgumentException("O nome não pode ficar em branco.");
        }

        this.nome = nome;
    }

    @Override
    public String toString(){
        return this.nome;
    }
}
