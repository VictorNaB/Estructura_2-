/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package ArbolGene;


public class Arbol<D extends Comparable> {
    private Nodo<D> raiz;
    
    
    public String inorden(){
        return inorden(raiz);
    }
    private String inorden(Nodo<D> r){
        if (r == null) {
            return "";
        }else{
            return inorden(r.getIzq()) + r.toString() + "\n" + inorden(r.getDer());
        }
    } 
    
    
    public void add(D dato){
        Nodo<D> insertar = new Nodo<>(dato);
        if (getRaiz() == null) {
           raiz = insertar; 
        }else{
            insert(getRaiz(), insertar);
        }
    
    }

    private void insert(Nodo<D> r, Nodo<D> d) {
        if (d.getDato().compareTo(r.getDato()) > 0) {
            if (r.getDer() ==  null) {
                r.setDer(d);
            }else{
                insert(r.getDer(), d);
            }
        }
        if (d.getDato().compareTo(r.getDato()) < 0) {
            if (r.getIzq() ==  null) {
                r.setIzq(d);
            }else{
                insert(r.getIzq(), d);
            }
        }
    }

    /**
     * @return the raiz
     */
    public Nodo<D> getRaiz() {
        return raiz;
    }
    
    public String maximo(){
        return maximo(raiz).toString();
    }

    private Nodo<D> maximo(Nodo<D> raiz) {
        if (raiz.getDer() !=  null) {
            return maximo(raiz.getDer());
        }
        return raiz;
    }
    
    public String minimo(){
        return minimo(raiz).toString();
    }

    private Nodo<D> minimo(Nodo<D> raiz) {
        if (raiz.getIzq()!=  null) {
            return minimo(raiz.getIzq());
        }
        return raiz;
    }
}
