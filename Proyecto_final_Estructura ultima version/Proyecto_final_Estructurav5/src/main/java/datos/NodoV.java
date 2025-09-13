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
class NodoV<V,A> implements Serializable{
    public V dato;
    public NodoV<V, A> abajo;
    public NodoA<V,A> der;

    public NodoV(V dato) {
        this.dato = dato;
        this.abajo = null;
        this.der = null;
    }
     
}
