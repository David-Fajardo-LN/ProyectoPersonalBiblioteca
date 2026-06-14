/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClasesLogicas;
import java.time.LocalDate;
/**
 *
 * @author User
 */
public class Libro implements Comparable<Libro>{
    private String isbn;
    private String titulo;
    private Autor autor;
    private String categoria;
    private LocalDate fechaPublicacion;
    private int disponibles;
    private int cantTotal;

    public Libro(String codigo, String titulo, Autor autor, String categoria, LocalDate fechaPublicacion, int disponibles, int cantTotal) {
        this.isbn = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.fechaPublicacion = fechaPublicacion;
        this.disponibles = disponibles;
        this.cantTotal = cantTotal;
    }

    public String getISBN() {
        return isbn;}
    public void setISBN(String codigo) {
        this.isbn = codigo;}
    public String getTitulo() {
        return titulo;}
    public void setTitulo(String titulo) {
        this.titulo = titulo;}
    public Autor getAutor() {
        return autor;}
    public void setAutor(Autor autor) {
        this.autor = autor;}
    public String getCategoria() {
        return categoria;}
    public void setCategoria(String categoria) {
        this.categoria = categoria;}
    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;}
    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;}
    public int getDisponibles() {
        return disponibles;}
    public void setDisponibles(int disponibles) {
        this.disponibles = disponibles;}
    public int getCantTotal() {
        return cantTotal;}
    public void setCantTotal(int cantTotal) {
        this.cantTotal = cantTotal;}
    
    public boolean verificarDisponibilidad(){
        if(disponibles != 0)
            return true;
        return false;}
    
    public void restarDisponibilidad(){
        disponibles -=1;}
    
    @Override
    public String toString() {
        String mensaje = "---------------- INFORMACION DE BIBLIOTECARIO ----------------";
        mensaje += "\nCodigo: "+isbn;
        mensaje += "\nTitulo: " + titulo;
        mensaje += "\nAutor: "+ autor.getNombre();
        mensaje += "\nCategoria: "+ categoria;
        mensaje += "\nFecha de Publicacion: "+ fechaPublicacion;
        mensaje += "\nCopias Disponibles: "+ disponibles;
        mensaje += "\nCopias Totales: "+ cantTotal;
        mensaje += "\n--------------------------------------------------";
        return mensaje;
    }
    
    @Override
    public int compareTo(Libro otro) {
        return this.isbn.compareTo(otro.isbn);
    }
    
}
