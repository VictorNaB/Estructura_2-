/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recorridos;

import datos.Grafo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import datos.Capitales;
import java.util.List;

/**
 *
 * @author pertu1019
 */
public class Bfs {
    private Grafo<Capitales, Integer> graf;
    private HashSet<Capitales> visitados;

    public Bfs(Grafo<Capitales, Integer> graf, int v) {
        this.graf = graf;
        visitados = new HashSet<>();
        profundidad2(v);
    }
    
    public void Anchura(int vi){
        LinkedList<Capitales> cola = new LinkedList<>();
        cola.addLast(graf.obtvertices(vi));
        visitados.add(graf.obtvertices(vi));
        while(!cola.isEmpty()){
            Capitales ver=cola.removeFirst();
            System.out.println(" "+ver);
            int pos=posicion(ver);
            List<Capitales> sucesores=graf.Sucesores(pos);
            for (Capitales sucesore : sucesores) {
                if(!visitados.contains(sucesore)){
                    cola.addLast(sucesore);
                    visitados.add(sucesore);
                }
            }
        }
    }
    
    String salida="";
    private String profundidad2(int v) {
        visitados.add(graf.obtvertices(v));
        salida+=" "+graf.obtvertices(v);
        List<Capitales> sucesores = graf.Sucesores(v);
        for (Capitales sucesore : sucesores) {
            if(!visitados.contains(sucesore)){
                profundidad2(posicion(sucesore));
            }
        }
        return salida;
    }
    
    private int posicion(Capitales vi) {
        for (int i = 0; i < graf.orden(); i++) {
            if(graf.obtvertices(i).equals(vi)){
                return i;
            }
        }
        return -1;
    }
    
}
