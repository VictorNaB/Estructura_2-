/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package umag.cminimos;

import umag.edatos.Grafo;

/**
 *
 * @author Estudiante
 */
public class Floyd {
    int f[][];
    int r[][];
    Grafo<String, Integer> g;

    public Floyd(Grafo<String, Integer> g) {
        this.g = g;
        int n= g.orden();
        f=new int [n][n];
        r=new int [n][n];
        for (int i = 0; i < f.length; i++) {
            for (int j = 0; j < f.length; j++) {
                r[i][j] = -1;
                f[i][j] = g.obtArista(i, j);
                
            }
            
        }
        cminimo();
    }
    
    @Override
    public String toString(){
        String lis="";
        for (int i = 0; i < f.length; i++) {
            for (int j = 0; j < f.length; j++) {
                lis+=" "+f[i][j];
                
            }
            lis+=" ";
        }
        return lis;
    }
    
    public void ruta(int i, int j){
        int k = r[i][j];
        if(k!=-1){
            ruta(i,k);
            System.out.println(" "+g.obtVertice(k));
            ruta (k,j);
        }
    }
    
    private void cminimo() {
        for (int k = 0; k < f.length; k++) {
            for (int i = 0; i < f.length; i++) {
                for (int j = 0; j < f.length; j++) {
                   int costo= f[i][k]+f[k][j];
                   if(costo<f[i][j]){
                       f[i][j] = costo;
                       r[i][j] = k;
                   }
                    
                }
                
                
            }
            
        }
    }
    
}
