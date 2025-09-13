package umag.ednl;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class GrafoEstMat<V,A>implements Grafo<V, A>{
    public ArrayList<V> vertices;
    public Object aristas [][];
    A inf;
    //contructor 
    public GrafoEstMat(A inf) {
        this.inf= inf;
        vertices = new ArrayList<>();
        aristas = new Object[1000][1000];
        ArrayList<ArrayList<V>> grafo = new ArrayList<>();
        for (int i = 0; i < aristas.length; i++) {
            for (int j = 0; j < aristas.length; j++) {
                if(i==j){//estamos en la diagonal 
                   aristas [i][j]=0;
                }else{
                    aristas[i][j]=inf;
                }
            }
        }
    }
    

    @Override
    public void insVertice(V x) {
        vertices.add(x);
    }

    @Override
    public V obtVertice(int pos) {
        if(validar(pos)){ //valida si esa posicion es correcta dentro del grafo
        return vertices.get(pos);   
        }
        return null;
      }

    @Override
    public void insArista(int vi, int vf, A costo) {
        if (validar(vi)&& validar(vf)) {
            aristas[vi][vf]=costo;
        } 
    }

    @Override
    public void elimArista(int vi, int vf) {
        aristas[vi][vf]=inf;
    }

    @Override
    public A obtArista(int vi, int vf) {
        return  (A) aristas[vi][vf];
    }

    @Override
    public int orden() {
        return vertices.size();
    }

    @Override
    public ArrayList<V> sucesores(int pos) {
        ArrayList<V> suc=new ArrayList<>();
        if(validar(pos)){
            for (int i = 0; i <orden(); i++) {
                if(pos!=i && aristas[pos][i]!=inf){
                    suc.add(obtVertice(i));
                }
            }
        }
        return suc;
    }
    
    public  ArrayList<V> antecesores( int pos) {
        ArrayList<V> antecesores = new ArrayList<>();
        if(validar(pos)){
            for (int i = 0; i < orden(); i++) {
                
                
            }
        }
        return antecesores;
    }
//    @Override
//    public String toString() {
//        return "GrafoEstMat{" + "vertices=" + vertices + ", aristas=" + mostrar() + ", inf=" + inf + '}';
//    }

    public String mostrar() {
        String lis = "\n "; 
        lis += vertices.toString()+"\n";
        for (int i = 0; i < orden(); i++) {
            for (int j = 0; j < orden(); j++) {
                lis += " "+aristas[i][j];
            }
            lis +="\n";
        }
        return lis;
    }

    public A infinito() {
        return inf;
    }

    public int costoArista(int vi, int vf) {
        if(validar(vi)&& validar(vf)){
            return (int) aristas[vi][vf];
        }
        return -1;
    }
    
    private boolean validar(int vi){
        if(vi>=0 && vi<orden()){
            return true;
        }
        return false;  
    }
  
}
