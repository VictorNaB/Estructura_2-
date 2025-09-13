/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package unimag.ed2;

import java.util.List;

/**
 *
 * @author ESTUDIANTE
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
