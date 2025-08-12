package model;


import java.time.LocalDate;

/**
 *
 * @author 2024020316
 */
public abstract class Publicacao {

    private final String titulo;
    private final LocalDate data;

    public Publicacao(String titulo, LocalDate data) {
        this.titulo = titulo;
        this.data = data;
    }

    public String getTitulo() {
        return titulo;
    }

    public LocalDate getData() {
        return data;
    }


}