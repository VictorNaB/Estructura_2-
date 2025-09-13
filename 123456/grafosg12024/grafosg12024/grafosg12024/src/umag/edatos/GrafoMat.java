/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package umag.edatos;

import java.util.ArrayList;

/**
 *
 * @author CARLOS
 */
public class GrafoMat<V,A> implements Grafo<V, A>{
    private ArrayList<V> vertices=new ArrayList<>();
    private Object aristas[][]=new Object[1000][1000];
    private A infinito;

    public GrafoMat(A infinito) {
        this.infinito = infinito;
        for (int i = 0; i < aristas.length; i++) {
            for (int j = 0; j < aristas.length; j++) {
                if(i==j){
                    aristas[i][j]=0;
                }else{
                    aristas[i][j]=infinito;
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
        return vertices.get(pos);
    }

    @Override
    public void insArista(int vi, int vf, A x) {
        aristas[vi][vf]=x;
    }

    @Override
    public void elimArista(int vi, int vf) {
        aristas[vi][vf]=infinito;
    }

    @Override
    public A obtArista(int vi, int vf) {
        return (A) aristas[vi][vf];
    }

    @Override
    public int orden() {
        return vertices.size();
                
    }

    @Override
    public A infinito() {
        return infinito;
    }

    @Override
    public ArrayList<V> sucesores(int vi) {
        ArrayList<V> suc=new ArrayList<>();
        for (int i = 0; i < orden(); i++) {
            if(aristas[vi][i]!=infinito && i!=vi){
                suc.add(obtVertice(i));
            }
        }
        return suc;
    }
    
}
