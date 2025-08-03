package org.example.atributes;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Data {
    private final LocalDate data;

    public Data(LocalDate data) {
        this.data = Objects.requireNonNull(data, "A data não pode ser nula");
    }

    public LocalDate getData(){
        return this.data;
    }

    @Override
    public String toString() {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return this.data.format(format);
    }
}
