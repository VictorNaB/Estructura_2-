/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

/**
 *
 * @author victo
 */
public class Arbolbinario {

    private Nodo<Integer> raiz;

    /**
     * @return the raiz
     */
    public Nodo<Integer> getRaiz() {
        return raiz;
    }

    public void creararbol() {
        raiz = new Nodo<>(10);
        raiz.izq = new Nodo<>(5);
        raiz.der = new Nodo<>(6);
        raiz.izq.izq = new Nodo<>(3);
        raiz.der.der = new Nodo<>(4);
        raiz.izq.izq.izq=new Nodo<>(8);
    }

    public Nodo encontrarpadre(int dato) {
        return encontrarpadre(raiz, dato);
    }

    private Nodo encontrarpadre(Nodo<Integer> r, int dato) {
        if (r == null && r.izq != null && r.izq.dato == dato || r.der != null && r.der.dato == dato) {
            return r;
        } else if (dato < r.dato) {
            return encontrarpadre(r.der, dato);
        } else {
            return encontrarpadre(r.der, dato);
        }

    }
    
    public boolean buscar(Nodo<Integer>r, int dato){
        if(r==null){
            return false;
        }
        if(r.dato==dato){
            return true;
        }
            return buscar(r.izq, dato) || buscar(r.der, dato);
    }
    
    public void listarnodos2hijos(Nodo<Integer> r){
        if(r!=null){
            listarnodos2hijos(r.izq);
            if(r.izq!=null && r.der!=null){
                System.out.println("Nodo con 2 hijos:"+ r.dato);
            }
        }else 
            listarnodos2hijos(r.der);
               
    }
    
    public void borrarDescendientes(Nodo<Integer> r, int dato) {
       if (r == null) {
           return;
        }

        if (r.izq != null && r.izq.dato == dato) {
            r.izq = null; // Borrar el hijo izquierdo si coincide con el dato
        }

        if (r.der != null && r.der.dato == dato) {
            r.der = null; // Borrar el hijo derecho si coincide con el dato
        }

        // Recorrer los subárboles izquierdo y derecho
        borrarDescendientes(r.izq, dato);
        borrarDescendientes(r.der, dato);
    }        
    
    public int ContarIzquierda(Nodo<Integer> r){
        if(r==null)
            return 0;
        else{
            int iz = 0;
            if(r.izq!=null)
                iz = 1;
     
        return iz +ContarIzquierda(r.izq)+ContarIzquierda(r.der);
        }
    }
        
        
    
    

}


