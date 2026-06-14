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
public class Usuario extends Persona implements Comparable<Usuario>{
    
    private ArrayList<Prestamo> prestamos;
    private ArrayList<Sancion> sanciones;
    
    public Usuario(String cedula, String nombre, String correo, String telefono) {
        super(cedula, nombre, correo, telefono);
        sanciones = new ArrayList<>();
        prestamos = new ArrayList<>();
    }
    public ArrayList<Prestamo> getPrestamos() {
        return prestamos;}
    public void setPrestamo(Prestamo p) {
        prestamos.add(p);}
    public ArrayList<Sancion> getSanciones() {
        return sanciones;}
    public void setSancion(Sancion s) {
        sanciones.add(s);} 
    
    public String toString() {
        String mensaje = "---------------- INFORMACION DE BIBLIOTECARIO ----------------";
        mensaje += "\nCedula: "+cedula;
        mensaje += "\nNombre: " + nombre;
        mensaje += "\nCorreo Electronico: "+ correo;
        mensaje += "\nNumero Telefonico: "+ telefono;
        mensaje += "\n--------------------------------------------------";
        return mensaje;
    }
    @Override
    public int compareTo(Usuario otro) {
        return this.cedula.compareTo(otro.cedula);
    }
}
