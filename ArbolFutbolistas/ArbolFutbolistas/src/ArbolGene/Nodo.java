/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ArbolGene;



public class Nodo<D extends Comparable> {
    private D dato;
    private Nodo<D> izq;
    private Nodo<D> der;

    public Nodo(D dato) {
        this.dato = dato;
    }

    @Override
    public String toString() {
        return "Nodo{" + "dato=" + dato.toString() + '}';
    }

    /**
     * @return the dato
     */
    public D getDato() {
        return dato;
    }

    /**
     * @param dato the dato to set
     */
    public void setDato(D dato) {
        this.dato = dato;
    }

    /**
     * @return the izq
     */
    public Nodo<D> getIzq() {
        return izq;
    }

    /**
     * @param izq the izq to set
     */
    public void setIzq(Nodo<D> izq) {
        this.izq = izq;
    }

    /**
     * @return the der
     */
    public Nodo<D> getDer() {
        return der;
    }

    /**
     * @param der the der to set
     */
    public void setDer(Nodo<D> der) {
        this.der = der;
    }
    
    
    
}
