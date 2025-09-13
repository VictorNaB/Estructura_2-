/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package unimag.ed2;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author guillermo
 */
public class Recorridos {
    private HashSet<Ciudad> visitados;
    Grafo<Ciudad, Integer> grafo;

    public Recorridos() {
        this.visitados=new HashSet<>();
    }
    
    public void dfs(Grafo<Ciudad, Integer> grafo,int v){
        this.grafo=grafo;
        visitados.clear();
        profundidad(v);
    }

    public String dfs2(Grafo<Ciudad, Integer> grafo,int v){
        this.grafo=grafo;
        visitados.clear();
        return profundidad2(v);
    }
    private void profundidad(int v) {
        visitados.add(grafo.obtVertice(v));
        System.out.println(" "+grafo.obtVertice(v));
        List<Ciudad> sucesores = grafo.sucesores(v);
        for (Ciudad sucesore : sucesores) {
            if(!visitados.contains(sucesore)){
                profundidad(posicion(sucesore));
            }
        }
    }

    private int posicion(Ciudad sucesore) {
        for (int i = 0; i < grafo.orden(); i++) {
            if(sucesore.equals(grafo.obtVertice(i))){
                return i;
            }
        }
        return -1;
    }
    public void bfs(Grafo<Ciudad, Integer> grafo,int v){
        this.grafo=grafo;
        visitados.clear();
        anchura(v);
    }

    private void anchura(int v) {
        LinkedList<Ciudad> cola = new LinkedList<>();
        cola.addLast(grafo.obtVertice(v));
        visitados.add(grafo.obtVertice(v));
        while(!cola.isEmpty()){
            Ciudad ver=cola.removeFirst();
            System.out.println(" "+ver);
            int pos=posicion(ver);
            List<Ciudad> sucesores=grafo.sucesores(pos);
            for (Ciudad sucesore : sucesores) {
                if(!visitados.contains(sucesore)){
                    cola.addLast(sucesore);
                    visitados.add(sucesore);
                }
            }
        }
    }
    
    String salida="";
    private String profundidad2(int v) {
         salida+=" "+grafo.obtVertice(v);
        visitados.add(grafo.obtVertice(v));
        List<Ciudad> sucesores = grafo.sucesores(v);
        for (Ciudad sucesore : sucesores) {
            if(!visitados.contains(sucesore)){
                profundidad2(posicion(sucesore));
            }
        }
        return salida;
    }
}
