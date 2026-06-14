/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BasesDatos;
import java.util.ArrayList;

import ClasesLogicas.Sancion;
import ClasesLogicas.Prestamo;
/**
 *
 * @author User
 */
public class SancionDatos {
    private ArrayList<Sancion> sanciones;
    
    public SancionDatos(){
        sanciones = new ArrayList<>();
    }

    public ArrayList<Sancion> getSanciones() {
        return sanciones;}

    public void setSancion(Sancion s) {
        sanciones.add(s);}
    
    public static SancionDatos runSancionesDatos(PrestamoDatos prestamoDatos) {
        SancionDatos sancionDatos = new SancionDatos();
        ArrayList<Prestamo> p = prestamoDatos.getPrestamos();

        sancionDatos.setSancion(new Sancion("S001", p.get(0), p.get(0).getU()));
        sancionDatos.setSancion(new Sancion("S002", p.get(1), p.get(1).getU()));
        sancionDatos.setSancion(new Sancion("S003", p.get(2), p.get(2).getU()));
        sancionDatos.setSancion(new Sancion("S004", p.get(3), p.get(3).getU()));
        sancionDatos.setSancion(new Sancion("S005", p.get(4), p.get(4).getU()));

        return sancionDatos;
    }  
}
