/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package unimag.ed2;
import java.util.ArrayList;

/**
 *
 * @author ESTUDIANTE
 */
public class Vertice<T> {
    private T vertice;
    ArrayList <Arista<T>> aristas=new ArrayList<>();
    
    public void addArista(Arista<T> arista){
        aristas.add(arista);
    }
    public Object costo(int pos){
        return aristas.get(pos).getCosto();
    }
    public Vertice(T vertice){
        this.vertice = vertice;
    }

    public T getVertice() {
        return vertice;
    }

    public ArrayList<Arista<T>> getAristas() {
        return aristas;
    }

    public void setVertice(T vertice) {
        this.vertice = vertice;
    }

    public void setAristas(ArrayList<Arista<T>> aristas) {
        this.aristas = aristas;
    }

    
    
    
    
}
