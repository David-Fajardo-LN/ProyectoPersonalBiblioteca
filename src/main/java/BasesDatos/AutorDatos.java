/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BasesDatos;
import java.util.ArrayList;
import ClasesLogicas.Autor;
import java.time.LocalDate;
/**
 *
 * @author User
 */
public class AutorDatos {
    private Boolean estado;
    private ArrayList<Autor> autores;

    private AutorDatos() {
        autores = new ArrayList<>();
    }

    public ArrayList<Autor> getAutores() {
        return autores;}

    public void setAutor(Autor a) {
        autores.add(a);}

    public Boolean getEstado() {
        return estado;}

    public void setEstado(Boolean estado) {
        this.estado = estado;}
    
    
    
    public static AutorDatos runAutorDatos() {
        AutorDatos autorDatos = new AutorDatos();

        autorDatos.setAutor(new Autor("Gabriel García Márquez", "Colombiana", LocalDate.of(1927, 3, 6)));
        autorDatos.setAutor(new Autor("Jorge Luis Borges", "Argentina", LocalDate.of(1899, 8, 24)));
        autorDatos.setAutor(new Autor("Isabel Allende", "Chilena", LocalDate.of(1942, 8, 2)));
        autorDatos.setAutor(new Autor("Mario Vargas Llosa", "Peruana", LocalDate.of(1936, 3, 28)));
        autorDatos.setAutor(new Autor("Pablo Neruda", "Chilena", LocalDate.of(1904, 7, 12)));
        autorDatos.setAutor(new Autor("Octavio Paz", "Mexicana", LocalDate.of(1914, 3, 31)));
        autorDatos.setAutor(new Autor("Julio Cortázar", "Argentina", LocalDate.of(1914, 8, 26)));
        autorDatos.setAutor(new Autor("Carlos Fuentes", "Mexicana", LocalDate.of(1928, 11, 11)));
        autorDatos.setAutor(new Autor("George Orwell", "Británica", LocalDate.of(1903, 6, 25)));
        autorDatos.setAutor(new Autor("Franz Kafka", "Checa", LocalDate.of(1883, 7, 3)));
        autorDatos.setAutor(new Autor("Fiódor Dostoievski", "Rusa", LocalDate.of(1821, 11, 11)));
        autorDatos.setAutor(new Autor("León Tolstói", "Rusa", LocalDate.of(1828, 9, 9)));
        autorDatos.setAutor(new Autor("Ernest Hemingway", "Estadounidense", LocalDate.of(1899, 7, 21)));
        autorDatos.setAutor(new Autor("Virginia Woolf", "Británica", LocalDate.of(1882, 1, 25)));
        autorDatos.setAutor(new Autor("Miguel de Cervantes", "Española", LocalDate.of(1547, 9, 29)));

        return autorDatos;
    }
    
    
    
    
}
