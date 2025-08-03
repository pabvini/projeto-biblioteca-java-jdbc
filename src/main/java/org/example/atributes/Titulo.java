package org.example.atributes;

public class Titulo {
    private final String titulo;

    public Titulo(String titulo) {
        if (titulo.isBlank() || titulo.equals(" ") || titulo == null){
            throw new IllegalArgumentException("O titulo não pode ser nulo.");
        }

        this.titulo = titulo;
    }

    @Override
    public String toString(){
        return this.titulo;
    }
}
