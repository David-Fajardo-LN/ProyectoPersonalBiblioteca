/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClasesLogicas;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 *
 * @author User
 */
public class Sancion implements Comparable<Sancion>{
    private String codigo;
    private String motivo;
    private Double monto;
    private boolean estado;
    private Prestamo p;
    private Usuario u;

    public Sancion(String codigo, Prestamo p, Usuario u) {
        
        long diasAtraso = ChronoUnit.DAYS.between(p.getFechaDevolucion(), LocalDate.now());
        
        this.codigo = codigo;
        this.motivo = "Devolucion fuera de fecha limite";
        this.monto= 3.50 * diasAtraso;
        this.estado = true;
        this.p = p;
        this.u=u;
    }

    public String getCodigo() {
        return codigo;}

    public void setCodigo(String codigo) {
        this.codigo = codigo;}

    public String getMotivo() {
        return motivo;}

    public Double getMonto() {
        return monto;}

    public boolean getEstado() {
        return estado;}

    public void sancionInactiva() {
        this.estado = false;}

    public Prestamo getPrestamo() {
        return p;}

    public void setPrestamo(Prestamo p) {
        this.p = p;}
    
    public void setUsuario(Usuario u){
        this.u=u;}
    
    public Usuario getUsuario(){
        return u;}
    
    public String toString() {
        String mensaje = "---------------- INFORMACION DE SANCION ----------------";
        mensaje += "\nCodigo: "+codigo;
        mensaje += "\nMotivo: " + motivo;
        mensaje += "\nMonto: "+ monto;
        mensaje += "\nPrestamo id: "+ p.getCodigo();
        mensaje += "\nUsuario: "+ u.getNombre();
        mensaje += "\nEstado: "+ estado;
        mensaje += "\n--------------------------------------------------";
        return mensaje;
    }
    @Override
    public int compareTo(Sancion otro) {
        return this.codigo.compareTo(otro.codigo);
    }
}
