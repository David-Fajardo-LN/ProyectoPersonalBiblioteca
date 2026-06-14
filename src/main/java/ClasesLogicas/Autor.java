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
public class Autor implements Comparable<Autor>{
    private String nombre;
    private String nacionalidad;
    private LocalDate fechaNacimiento;

    public Autor(String nombre, String nacionalidad, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNombre() {
        return nombre;}

    public void setNombre(String nombre) {
        this.nombre = nombre;}

    public String getNacionalidad() {
        return nacionalidad;}

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;}

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;}

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;}

    @Override
    public String toString() {
        String mensaje = "---------------- INFORMACION DE AUTOR ----------------";
        mensaje += "\nNombre: "+nombre;
        mensaje += "\nNacionalidad: " + nacionalidad;
        mensaje += "\nFecha de Nacimiento: "+ fechaNacimiento;
        mensaje += "\n--------------------------------------------------";
        return mensaje;
    }
    
    @Override
    public int compareTo(Autor otro) {
        return this.nombre.compareTo(otro.nombre);
    }
}
