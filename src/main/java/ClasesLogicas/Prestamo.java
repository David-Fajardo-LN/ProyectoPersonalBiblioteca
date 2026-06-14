/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClasesLogicas;
import java.time.LocalDate;
import java.util.Objects;

/**
 *
 * @author User
 */
public class Prestamo implements Comparable<Prestamo>{
    private String codigo;
    private Usuario u;
    private Libro l;
    private LocalDate fechaPrestamo;
    private LocalDate fechaLimite;
    private LocalDate fechaDevolucion;
    private boolean estado;

    public Prestamo(String codigo, Usuario u, Libro l) {
        this.codigo = codigo;
        this.u = u;
        this.l = l;
        this.fechaPrestamo = LocalDate.now();
        this.fechaLimite = fechaPrestamo.plusDays(3);
        this.estado = true;
    }

    public String getCodigo() {
        return codigo;}
    
    public void setCodigo(String codigo) {
        this.codigo = codigo;}
    
    public Usuario getU() {
        return u;}
    
    public void setUsuario(Usuario u) {
        this.u = u;}
    
    public Libro getLibro() {
        return l;}
    
    public void setL(Libro l) {
        this.l = l;}
    
    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;}
    
    public LocalDate getFechaLimite() {
        return fechaLimite;}

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;}
    
    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;}

    public boolean getEstado() {
        return estado;}

    public void prestamoCancelado() {
        this.estado = false;}

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 83 * hash + Objects.hashCode(this.codigo);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        final Prestamo other = (Prestamo) obj;
        return Objects.equals(this.codigo, other.codigo);
    }
    
    public String toString() {
        String mensaje = "---------------- INFORMACION DE PRESTAMO ----------------";
        mensaje += "\nCodigo: "+codigo;
        mensaje += "\nUsuario: " + u.getNombre();
        mensaje += "\nLibro ISBN: "+ l.getISBN();
        mensaje += "\nFecha de Prestamo: "+ fechaPrestamo;
        mensaje += "\nFecha Limite de devolucion: "+ fechaLimite;
        mensaje += "\nFecha de evolucion: "+ (fechaDevolucion != null?fechaDevolucion: "----");
        mensaje += "\nEstado: "+ estado;
        mensaje += "\n--------------------------------------------------";
        return mensaje;
    }
    @Override
    public int compareTo(Prestamo otro) {
        return this.codigo.compareTo(otro.codigo);
    }
}
