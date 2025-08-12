/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.algo;

/**
 *
 * @author cr430
 */
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Libro> libros;
    private static int totalLibros = 0;

    public Biblioteca() {
        this.libros = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
        totalLibros++;
        System.out.println(" Libro agregado: " + libro);
    }

    public void mostrarLibros() {
        System.out.println(" Libros en esta biblioteca:");
        for (Libro libro : libros) {
            System.out.println("- " + libro);
        }
    }

    public static int getTotalLibros() {
        return totalLibros;
    }
}
