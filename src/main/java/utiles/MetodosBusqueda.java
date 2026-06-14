/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utiles;
import java.util.ArrayList;
/**
 *
 * @author User
 */
public class MetodosBusqueda {
    
    private static <T extends Comparable<T>> int busquedaLineal(ArrayList<T> lista, T buscado) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).compareTo(buscado) == 0) {
                return i;
            }
        }
        return -1;
    }
    
    private static <T extends Comparable<T>> int busquedaBinaria(ArrayList<T> lista, T objetivo) {
        int inicio = 0;
        int fin = lista.size() - 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            int comparacion = lista.get(medio).compareTo(objetivo);

            if (comparacion == 0) {
                return medio;
            } else if (comparacion < 0) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return -1;
    }
    
    public static <T extends Comparable<T>> int buscar(ArrayList<T> lista, T buscado) {
        if (lista.size() < 15) {
            return busquedaLineal(lista, buscado);
        } else {
            MetodosOrdenamiento.ordenarDatos(lista);
            return busquedaBinaria(lista, buscado);
        }
    }
}
