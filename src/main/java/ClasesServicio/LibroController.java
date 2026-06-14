/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ClasesServicio;

import java.util.ArrayList;
import BasesDatos.LibroDatos;
import ClasesLogicas.Libro;
import utiles.MetodosOrdenamiento;
import utiles.MetodosBusqueda;

/**
 *
 * @author User
 */
public class LibroController {

    private LibroDatos libroDatos;

    public LibroController(LibroDatos libroDatos) {
        this.libroDatos = libroDatos;
    }
    
    public void mostrarInformacionPorCodigo(String codigo) {
        ArrayList<Libro> l = libroDatos.getLibros();
        Libro libroTemporal = new Libro(codigo, null, null, null, null, 0, 0);
        int indice = MetodosBusqueda.buscar(l, libroTemporal);
        
        if (indice == -1) {
            System.out.println("Libro no encontrado");
        } else {
            System.out.println(l.get(indice));
        }
    }
}

