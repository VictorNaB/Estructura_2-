/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import java.io.Serializable;

/**
 *
 * @author pertu1019
 */
public class NodoA<V,A> implements Serializable{
    public V vertice;
    public A arista;
    public NodoA<V, A> der;

    public NodoA(V vertice, A arista) {
        this.vertice = vertice;
        this.arista = arista;
        this.der = null;
    }
}
