/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.itses.electrisidad.ct.algo;

/**
 *
 * @author cr430
 */
public class Main {
    public static void main(String[] args) {
        Libro libro1 = new Libro("King of The Mysteries", "Cuttlefish That Loves Diving", 2018);
        Libro libro2 = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967);
        Libro libro3 = new Libro("1984", "George Orwell", 1949);

        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");
        biblioteca.agregarLibro(libro1);
        biblioteca.agregarLibro(libro2);
        biblioteca.agregarLibro(libro3);

        biblioteca.mostrarLibros();
        System.out.println("\nTotal general de libros registrados: " + Libro.getTotalLibros());
    }
}