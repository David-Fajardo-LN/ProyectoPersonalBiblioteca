/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BasesDatos;
import java.util.ArrayList;
import java.time.LocalDate;
import ClasesLogicas.Libro;
import ClasesLogicas.Autor;
/**
 *
 * @author User
 */
public class LibroDatos {
    private Boolean estado;
    private ArrayList<Libro> libros;
    
    private LibroDatos(){
        libros = new ArrayList<>();
    }

    public ArrayList<Libro> getLibros() {
        return libros;}

    public void setLibro(Libro l) {
        libros.add(l);}

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }
    
    
    
    public static LibroDatos runLibroDatos(AutorDatos autorDatos) {
        LibroDatos libroDatos = new LibroDatos();
        ArrayList<Autor> a = autorDatos.getAutores();

        libroDatos.setLibro(new Libro("978-0307474728", "Cien Años de Soledad",        a.get(0),  "Novela",        LocalDate.of(1967, 5, 30),  3, 5));
        libroDatos.setLibro(new Libro("978-0307950925", "El Amor en los Tiempos del Cólera", a.get(0), "Novela", LocalDate.of(1985, 9, 5),  2, 4));
        libroDatos.setLibro(new Libro("978-0802130211", "Ficciones",                    a.get(1),  "Cuentos",       LocalDate.of(1944, 1, 1),  4, 6));
        libroDatos.setLibro(new Libro("978-0060931674", "La Casa de los Espíritus",     a.get(2),  "Novela",        LocalDate.of(1982, 1, 1),  2, 3));
        libroDatos.setLibro(new Libro("978-0312420185", "La Ciudad y los Perros",       a.get(3),  "Novela",        LocalDate.of(1963, 1, 1),  3, 5));
        libroDatos.setLibro(new Libro("978-0374529529", "Veinte Poemas de Amor",        a.get(4),  "Poesía",        LocalDate.of(1924, 1, 1),  5, 7));
        libroDatos.setLibro(new Libro("978-0802150547", "El Laberinto de la Soledad",   a.get(5),  "Ensayo",        LocalDate.of(1950, 1, 1),  2, 4));
        libroDatos.setLibro(new Libro("978-0394722009", "Rayuela",                      a.get(6),  "Novela",        LocalDate.of(1963, 6, 28), 3, 5));
        libroDatos.setLibro(new Libro("978-0374134815", "Terra Nostra",                 a.get(7),  "Novela",        LocalDate.of(1975, 1, 1),  1, 3));
        libroDatos.setLibro(new Libro("978-0451524935", "1984",                         a.get(8),  "Distopía",      LocalDate.of(1949, 6, 8),  5, 8));
        libroDatos.setLibro(new Libro("978-0805209990", "La Metamorfosis",              a.get(9),  "Novela corta",  LocalDate.of(1915, 1, 1),  4, 6));
        libroDatos.setLibro(new Libro("978-0140449136", "Crimen y Castigo",             a.get(10), "Novela",        LocalDate.of(1866, 1, 1),  2, 4));
        libroDatos.setLibro(new Libro("978-0140447934", "Ana Karenina",                 a.get(11), "Novela",        LocalDate.of(1877, 1, 1),  3, 5));
        libroDatos.setLibro(new Libro("978-0684801469", "El Viejo y el Mar",            a.get(12), "Novela",        LocalDate.of(1952, 9, 1),  4, 6));
        libroDatos.setLibro(new Libro("978-0156949606", "Mrs Dalloway",                 a.get(13), "Novela",        LocalDate.of(1925, 5, 14), 2, 4));

        return libroDatos;
    }
    
    
    
}
