/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package umag.ednl;

import java.util.List;

/**
 *
 * @author Anderson
 */

public interface Grafo<V,A> {
    void insVertice(V x);
    V obtVertice(int pos);
    void insArista(int vi, int vf, A x);
    A obtArista(int vi, int vf);
    void elimArista(int vi, int vf);
    String toString();
    int orden(); //num vertices
    List<V> sucesores(int pos);
}
