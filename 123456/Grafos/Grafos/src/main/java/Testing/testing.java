/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Testing;

import Datos.GrafoMat;
import Datos.Grafos;

/**
 *
 * @author Estudiante
 */
public class testing {
    public static void main(String[] args) {
        Grafos<String, Integer> grafo= CrearGrafo();
        mostrar(grafo);
        System.out.println(""+grafo.Sucesores(5).toString());
        
    }

    private static Grafos<String, Integer> CrearGrafo() {
       Grafos<String, Integer> gra= new GrafoMat<>(9999999);
       gra.insertar("A");
       gra.insertar("B");
       gra.insertar("C");
       gra.insertar("D");
       gra.insertar("E");
       
       gra.inArista(0, 2, 12);
       gra.inArista(0, 3, 60);
       gra.inArista(1, 0, 10);
       
       gra.inArista(2,1,20);
       gra.inArista(2, 3,32);
       
       gra.inArista(4, 0, 7);
       
       return gra;
       
       
    }

    private static void mostrar(Grafos<String, Integer> grafo) {
        for (int i = 0; i < grafo.orden(); i++) {
            System.out.print(""+grafo.obtener(i)+ " ");
            for (int j = 0; j < grafo.orden(); j++) {
                System.out.print(""+ grafo.obtArista(i, j));
                
            }
            System.out.println("");
        }
    }
    
}
// Hallar los antecesores de un vertices 
// Hallar el vertice con mas salidas 