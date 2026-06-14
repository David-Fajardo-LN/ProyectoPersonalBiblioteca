/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClasesLogicas;
import java.util.ArrayList;
/**
 *
 * @author User
 */
public class Bibliotecario extends Persona implements Comparable<Bibliotecario>{
    
    private String planta;
    private ArrayList<Prestamo> prestamos;

    public Bibliotecario(String planta, String cedula, String nombre, String correo, String telefono) {
        super(cedula, nombre, correo, telefono);
        this.planta = planta;
        prestamos = new ArrayList<>();
    }
    public String getPlanta() {
        return planta;}
    public void setPlanta(String planta) {
        this.planta = planta;}
    public ArrayList<Prestamo> getPrestamos() {
        return prestamos;}
    public void setPrestamo(Prestamo p) {
        prestamos.add(p);}
    
    @Override
    public String toString() {
        String mensaje = "---------------- INFORMACION DE BIBLIOTECARIO ----------------";
        mensaje += "\nCedula: "+cedula;
        mensaje += "\nNombre: " + nombre;
        mensaje += "\nCorreo Electronico: "+ correo;
        mensaje += "\nNumero Telefonico: "+ telefono;
        mensaje += "\nPlanta Asignada: "+ planta;
        mensaje += "\n--------------------------------------------------";
        return mensaje;
    }
    
    @Override
    public int compareTo(Bibliotecario otro) {
        return this.cedula.compareTo(otro.cedula);
    }
}
