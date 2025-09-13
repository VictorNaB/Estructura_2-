/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;
import java.io.*;

/**
 *
 * @author pertu1019
 */
public class CombSort {
    // Para encontrar la brecha entre elementos.
    int getNextGap(int gap){
        // Brecha de contracción por factor de contracción
        gap = (gap*10)/13;
        if (gap < 1)
            return 1;
        return gap;
    }
 
    // Función para ordenar arr[] usando Comb Sort
    void sort(int arr[]){
        int n = arr.length;
 
        // inicializar la brecha(gap)
        int gap = n;
 
        // Inicializar intercambiado(swapped) como verdadero para asegurarse de que
        // el bucle se ejecuta
        boolean swapped = true;
 
        // Sigue corriendo mientras la brecha sea mayor que 1 y el último
        // la iteración provocó un intercambio
        while (gap != 1 || swapped == true){
            // Encuentra el siguiente espacio
            gap = getNextGap(gap);
 
            // Inicializar intercambiado como falso para que podamos
            // comprobar si el intercambio ocurrió o no
            swapped = false;
 
            // Comparar todos los elementos con la brecha actual
            for (int i=0; i<n-gap; i++){
                if (arr[i] > arr[i+gap]){
                    //Intercambiar arr[i] y arr[i+gap]
                    int temp = arr[i];
                    arr[i] = arr[i+gap];
                    arr[i+gap] = temp;
 
                    // conjunto intercambiado
                    swapped = true;
                }
            }
        }
    }
 
    // Driver method
    public static void main(String args[])
    {
        CombSort ob = new CombSort();
        int arr[] = {8, 4, 1, 56, 3, -44, 23, -6, 28, 0};
        ob.sort(arr);
 
        System.out.println("sorted array");
        for (int i=0; i<arr.length; ++i)
            System.out.print(arr[i] + " ");
    }
}
