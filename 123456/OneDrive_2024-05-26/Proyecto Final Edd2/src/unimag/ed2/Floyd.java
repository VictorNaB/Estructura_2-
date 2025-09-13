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
public class Floyd {
    private Grafo<Ciudad, Integer> grafo;
    private int F[][];
    private int r[][];

    public int[][] getR() {
        return r;
    }
    
    
    public int[][] getF() {
        return F;
    }

    public Floyd(Grafo<Ciudad, Integer> grafo) {
        this.grafo = grafo;
        int n=grafo.orden();
        F=new int[n][n];
        r=new int [n][n];
        for (int i = 0; i < F.length; i++) {
            for (int j = 0; j < F.length; j++) {
                if(i!=j){
                    if(grafo.obtArista(i, j)!=null){
                        F[i][j]=grafo.obtArista(i, j);
                    }else{
                        F[i][j]=999999;
                    }
                }
                r[i][j]=-1;
            }
            
        }
        cminimo();
    }

    public void ruta(int vi, int vf){
        int k=r[vi][vf];
        if(k!=-1){
            ruta(vi,k);
            System.out.println(" "+grafo.obtVertice(k));
            ruta(k,vf);
        }
    }
    String ruta="";
    public String rutaString(int vi, int vf){
        int k=r[vi][vf];
        if(k!=-1){
            rutaString(vi,k);
            ruta+=" "+grafo.obtVertice(k).toString();
            rutaString(k,vf);
        }
        return ruta;
    }
    
    private void cminimo() {
        for (int k = 0; k < F.length; k++) {
            for (int i = 0; i < F.length; i++) {
                for (int j = 0; j < F.length; j++) {
                    if(F[i][k]+F[k][j]<F[i][j]){
                        F[i][j]=F[i][k]+F[k][j];
                        r[i][j]=k;
                    }
                    
                }
                
            }
            
        }
    }
    
    
    
    
}
