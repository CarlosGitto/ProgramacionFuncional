// Archivo: Libro.java
package org.example.entidades;

public class Libro {

    private final String titulo;
    private final String autor;
    private final int paginas;
    private final double precio;

    public Libro(String titulo, String autor, int paginas, double precio) {
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
        this.precio = precio;
    }

    // Getters
    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getPaginas() {
        return paginas;
    }

    public double getPrecio() {
        return precio;
    }

    // (Útil para imprimir el objeto)
    @Override
    public String toString() {
        return "Libro [titulo=" + titulo + ", autor=" + autor + ", paginas=" + paginas + ", precio=" + precio + "]";
    }
}