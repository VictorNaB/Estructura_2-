/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package unimag.ed2;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ESTUDIANTE
 */
public class GrafoDinamico<V,A> implements Grafo<V,A>{
    ArrayList<Vertice<V>> vertices =new ArrayList<>();
    
    public void insVertice(V x){
        vertices.add(new Vertice<>(x));
    }
    
    public V obtVertice(int pos){
        for (int i = 0; i < vertices.size(); i++) {
            Vertice<V> get = vertices.get(i);
            if(pos==i){
                return vertices.get(i).getVertice();
            }
        }
        return null;
    }

    @Override
    public void insArista(int vi, int vf, A x) {
        if(vi<vertices.size()&&vf<vertices.size()){
            vertices.get(vi).addArista(new Arista<>(obtVertice(vf), x));
        }
    }

    @Override
    public A obtArista(int vi, int vf) {
        Vertice ver=vertices.get(vi);
        ArrayList<Arista<V>> aristas= ver.getAristas();
        for (int i = 0; i < aristas.size(); i++) {
            Arista<V> aris= aristas.get(i);
            if(aris.getSucesor().equals(obtVertice(vf))){
                return (A) aris.getCosto();
            }
        }
        return null;
    }

    @Override
    public void elimArista(int vi, int vf) {
        Vertice ver=vertices.get(vi);
        ArrayList<Arista<V>> aristas= ver.getAristas();
        for (int i = 0; i < aristas.size(); i++) {
            Arista<V> aris= aristas.get(i);
            if(aris.getSucesor().equals(obtVertice(vf))){
                aristas.remove(i);
                break;
            }
        }
    }

    @Override
    public int orden() {
        return vertices.size();
    }

    @Override
    public List<V> sucesores(int pos) {
        ArrayList<V> suce=new ArrayList<>();
        Vertice<V> ver= vertices.get(pos);
        ArrayList<Arista<V>> aristas=ver.getAristas();
        for (int i = 0; i < aristas.size(); i++) {
            suce.add(aristas.get(i).getSucesor());
        }
        return suce;
    }
    
    @Override
    public String toString(){
        String mos="";
        for (Vertice<V> vertice : vertices) {
            mos+=""+vertice.getVertice().toString()+"\t";
            ArrayList<Arista<V>> aristas=vertice.getAristas();
            for (Arista<V> arista : aristas) {
                mos+=" "+arista.getSucesor()+" "+arista.getCosto();
            }
            mos+="\n";
        }
        return mos;
    }
    
}
