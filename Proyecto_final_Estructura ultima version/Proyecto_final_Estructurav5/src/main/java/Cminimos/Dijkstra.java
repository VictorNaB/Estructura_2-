/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Cminimos;

import datos.Aeropuerto;
import datos.Grafo;
import java.util.Arrays;
import java.util.HashSet;
import datos.Capitales;

/**
 *
 * @author victo
 */
public class Dijkstra {
    public int d[];
    public int distancia;
    Grafo<Capitales,Integer> g;
    private HashSet<Capitales> S;
    private int pos;
   

    public Dijkstra(Grafo<Capitales, Integer> grafo, int distancia){
        this.g= grafo;
        this.distancia = distancia;
        d = new int[g.orden()];
        S = new HashSet<>();
        for (int i = 0; i < g.orden(); i++) {
           if(i==distancia){
               d[i]=0;
           }else{ 
               d[i]=Integer.MAX_VALUE;
           }
        }
        Minimo();
    }
    
    

    
    
    public String toString(){
        return Arrays.toString(d);
    }

    private void Minimo() {
       S.add(g.obtvertices(distancia));
        for (int i = 0; i < g.orden(); i++) {
            int v = menor();
            S.add(g.obtvertices(v));
            for (int w = 0; w < g.orden(); w++) {
                if(!S.contains(w)){
                    d[w] = Integer.min(d[w], d[v]+g.obtArista(v,w));
                }
            }
        }
    }

    private int menor() {
        int vm = g.orden(); int menor = g.infinito();
        for (int i = 0; i < g.orden(); i++) {
            if(!S.contains(i)){
                if(d[i] < menor){
                    menor = d[i];
                    vm = i;
                }
            }
        }
        return vm;
    }
    
    
}

