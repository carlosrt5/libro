/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.algo;

/**
 *
 * @author cr430
 */
public class Libro {
    private String titulo;
    private String autor;
    private int año;
    private String genero;

    public Libro(String titulo, String autor, int año, String genero) {
        this.titulo = titulo;
        this.autor = autor;
        this.año = año;
        this.genero = genero;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAño() { return año; }
    public String getGenero() { return genero; }

    @Override
    public String toString() {
        return "'" + titulo + "' por " + autor + " (" + año + ") - Genero: " + genero;
    }
}
