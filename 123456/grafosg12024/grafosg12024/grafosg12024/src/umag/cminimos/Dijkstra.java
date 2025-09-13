/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package umag.cminimos;

import java.util.Arrays;
import java.util.HashSet;
import umag.edatos.Grafo;

/**
 *
 * @author Estudiante
 */
public class Dijkstra {
    
    private int d[];
    private HashSet<Integer> s;
    private int posi;
    Grafo<String, Integer> g;

    public Dijkstra(int posi, Grafo<String, Integer> g) {
        this.posi = posi;
        this.g = g;
        d= new int[g.orden()];
        s= new HashSet<>();
        for (int i = 0; i < g.orden(); i++) {
            d[i]=g.obtArista(posi, i);
        }
        cminimo();
    }

   
    @Override
    public String toString(){
        return Arrays.toString(d);
    }
    
    private void cminimo() {
        s.add(posi);
        for (int i = 0; i < g.orden(); i++) {
            int v=menor ();
            s.add(v);
            for (int w = 0; w < g.orden(); w++) {
                if(!s.contains(w)){
                    d[w]=Integer.min(d[w], d[v]+g.obtArista(v, w));
                }
            }
        }
    }

    private int menor() {
        int vm=0; int menor = g.infinito();
        for (int i = 0; i < g.orden(); i++) {
            if(!s.contains(i)){
                if(d[i]<menor){
                    menor=d[i];
                    vm=i;
                }
            }
        }
        return vm;
    }

    
    
    
    
    
}
