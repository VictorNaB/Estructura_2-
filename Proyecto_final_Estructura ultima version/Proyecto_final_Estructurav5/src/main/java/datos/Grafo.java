/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package datos;

import java.util.ArrayList;

/**
 *
 * @author victo
 */
public interface Grafo<V, A> {
    void invertices(V x);
    V obtvertices(int pos);
    void inArista(int Vi, int vf, A x);
    void elimArista(int Vi,int vf);
    A obtArista(int Vi, int vf);
    int orden();
    A infinito();
    ArrayList<V> Sucesores(int Vi);
    void mostrar();

    
}
