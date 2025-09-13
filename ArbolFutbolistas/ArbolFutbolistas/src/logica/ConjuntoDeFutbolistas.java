/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package logica;

import ArbolGene.Arbol;
import ArbolGene.Nodo;


public class ConjuntoDeFutbolistas {
    Arbol<Futbolista> futbolistas = new Arbol<>();
    
    public void addFutbolista(Futbolista x){
        futbolistas.add(x);
    }
    
    public String listadoDeFutbolistas(){
        return futbolistas.inorden();
    }
    
    public String futbolistaConCamisetaMasAlta(){
        return fCMC(futbolistas.getRaiz()).getDato().toString();        
    }

    private Nodo<Futbolista> fCMC(Nodo<Futbolista> raiz) {
        if (raiz.getDer() != null) {
            return fCMC(raiz.getDer());
        }
        return raiz;
    }
    
    public String futbolistaConCamisetaMasBaja(){
        return fMCB(futbolistas.getRaiz()).getDato().toString();        
    }

    private Nodo<Futbolista> fMCB(Nodo<Futbolista> raiz) {
        if (raiz.getIzq()!= null) {
            return fCMC(raiz.getIzq());
        }
        return raiz;
    }
    
    public String mayorArbol(){
        return futbolistas.maximo();
    }
    public String menorArbol(){
        return futbolistas.minimo();
    }
}
