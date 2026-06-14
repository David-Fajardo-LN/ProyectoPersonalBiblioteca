/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClasesLogicas;

import java.util.Objects;

/**
 *
 * @author User
 */
public class Persona {
    
    protected String cedula;
    protected String nombre;
    protected String correo;
    protected String telefono;
    protected boolean esValido;

    public Persona(String cedula, String nombre, String correo, String telefono) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.esValido = true;
    }

    public String getCedula() {
        return cedula;}

    public void setCedula(String cedula) {
        this.cedula = cedula;}

    public String getNombre() {
        return nombre;}

    public void setNombre(String nombre) {
        this.nombre = nombre;}

    public String getCorreo() {
        return correo;}

    public void setCorreo(String correo) {
        this.correo = correo;}

    public String getTelefono() {
        return telefono;}

    public void setTelefono(String telefono) {
        this.telefono = telefono;}

    public boolean isEsValido() {
        return esValido;}

    public void setNoEsValido() {
        this.esValido = false;}

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 47 * hash + Objects.hashCode(this.cedula);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        final Persona other = (Persona) obj;
        return Objects.equals(this.cedula, other.cedula);
    }
    
    
    
    
}
