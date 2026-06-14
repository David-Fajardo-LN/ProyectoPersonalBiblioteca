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
public class MetodosOrdenamiento {
    public MetodosOrdenamiento(){}
    
    private static <T extends Comparable<T>> void insertionSort(ArrayList<T> lista){
        int n = lista.size();
        for(int i = 1; i<n; i++){
            T llave = lista.get(i);
            int j = i-1;
            while(j>=0 && lista.get(j).compareTo(llave)>0){
              lista.set(j + 1, lista.get(j));
              j -=1;
            }
            lista.set(j+1, llave);
        }
    }
    
    private static <T extends Comparable<T>> void bubbleSort(ArrayList<T> lista){
        int n = lista.size();
        for(int i = 0; i<n; i++){
            boolean cambio = false;
            for(int j=0; j<n-1-i;j++){
                if (lista.get(j).compareTo(lista.get(j + 1)) > 0) {
                    T temp = lista.get(j);
                    lista.set(j, lista.get(j + 1));
                    lista.set(j + 1, temp);
                    cambio = true;
                }
            }
            if(!cambio)
                return;
        }
    }
    
    public static <T extends Comparable<T>> void ordenarDatos(ArrayList<T> lista) {
        if (lista.size() < 30) {
            bubbleSort(lista);
        } else {
            insertionSort(lista);
        }
    }
}
