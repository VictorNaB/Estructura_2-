/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package umag.testing;

import umag.cminimos.Dijkstra;
import umag.cminimos.Floyd;
import umag.edatos.Grafo;
import umag.edatos.GrafoMat;

/**
 *
 * @author CARLOS
 */
public class Prueba {
    public static void main(String[] args) {
        Grafo<String,Integer> grafo=crearGrafo();
        mostrar(grafo);
        System.out.println(" "+grafo.sucesores(2).toString());
        //grafo y vertice hallar antecesores
        //vertices con más salidas
//        Dijkstra di=new Dijkstra(0, grafo);
//        System.out.println(" "+di.toString());
        
        Floyd f=new Floyd(grafo);
        System.out.println(" "+f.toString());
        f.ruta(4, 1);
    }

    private static Grafo<String, Integer> crearGrafo() {
        Grafo<String,Integer> gra=new GrafoMat<>(999999);
        gra.insVertice("A");
        gra.insVertice("B");
        gra.insVertice("C");
        gra.insVertice("D");
        gra.insVertice("E");
        
        gra.insArista(0, 2,12);
        gra.insArista(0, 3,60);
        gra.insArista(1, 0,10);
        
        gra.insArista(2, 1,20);
        gra.insArista(2, 3,32);
        
        gra.insArista(4, 0,7);
        
        return gra;
    }

    private static void mostrar(Grafo<String, Integer> grafo) {
        for (int i = 0; i < grafo.orden(); i++) {
            System.out.print(""+grafo.obtVertice(i)+" ");
            for (int j = 0; j < grafo.orden(); j++) {
                System.out.print(" "+grafo.obtArista(i, j));
            }
            System.out.println("");
        }
    }
    
}
