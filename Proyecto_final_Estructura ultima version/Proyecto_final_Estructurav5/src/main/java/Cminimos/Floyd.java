/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Cminimos;

import datos.Grafo;
import datos.Capitales;

/**
 *
 * @author victo
 */
public class Floyd {
    Grafo<Capitales, Integer>g;
    
  public String caminoMasCorto(Grafo<Capitales,Integer> g, int ciudadOrigen, int ciudadDestino) {
    int vertices = g.orden();
    long[][] matrizAdyacencia = new long[vertices][vertices];
    String[][] caminosAuxiliares = new String[vertices][vertices];
    String caminoMasCorto = "";

    // Inicialización de la matriz de adyacencia y caminosAuxiliares
    for (int i = 0; i < vertices; i++) {
        for (int j = 0; j < vertices; j++) {
            if (i == j) {
                matrizAdyacencia[i][j] = 0; // Distancia de un vértice a sí mismo es 0
                caminosAuxiliares[i][j] = ""; // No hay camino auxiliar para ir de un vértice a sí mismo
            } else {
                int distancia = g.obtArista(i, j);
                if (distancia == g.infinito()) {
                    matrizAdyacencia[i][j] = Long.MAX_VALUE; // Representa la falta de conexión
                } else {
                    matrizAdyacencia[i][j] = distancia;
                }
                caminosAuxiliares[i][j] = j + ""; // El camino auxiliar para ir de i a j es directamente a j
            }
        }
    }

    // Algoritmo de Floyd-Warshall
    for (int k = 0; k < vertices; k++) {
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                if (matrizAdyacencia[i][k] != Long.MAX_VALUE && matrizAdyacencia[k][j] != Long.MAX_VALUE) {
                    long distancia = matrizAdyacencia[i][k] + matrizAdyacencia[k][j];
                    if (distancia < matrizAdyacencia[i][j]) {
                        matrizAdyacencia[i][j] = distancia;
                        caminosAuxiliares[i][j] = caminosAuxiliares[i][k] + ", " + j;
                    }
                }
            }
        }
    }

    // Obtener el camino más corto entre ciudadOrigen y ciudadDestino
    caminoMasCorto = "El camino más corto desde " + g.obtvertices(ciudadOrigen).getCapital() + " hasta " + g.obtvertices(ciudadDestino).getCapital() + " es: ";
    caminoMasCorto += caminosAuxiliares[ciudadOrigen][ciudadDestino];

    return caminoMasCorto;
}
   
}
