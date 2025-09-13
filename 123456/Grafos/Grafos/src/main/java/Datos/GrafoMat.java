/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Datos;
import java.util.ArrayList;
/**
 *
 * @author Estudiante
 */
public class GrafoMat<V, A> implements Grafos<V, A> {
    private ArrayList<V> vertices=new ArrayList<>();
    private Object aristas[][]=new Object[10000][10000];
    private A infinto;

    public GrafoMat(A infinto) {
        this.infinto = infinto;
        for (int i = 0; i <aristas.length; i++) {
            for (int j = 0; j < aristas.length; j++) {
                if(i==j){
                    aristas[i][j]=0;
                }else{
                    aristas[i][j]=infinto;
                }
                
            }
            
        }
            
            
        
    }
    
    
    
    @Override
    public void insertar(V x) {
       vertices.add(x);
    }

    @Override
    public V obtener(int pos) {
       return vertices.get(pos);
    }

    @Override
    public void inArista(int Vi, int vf, A x) {
        aristas[Vi][vf]=x;
    }

    @Override
    public void elimArista(int vi, int vf) {
      aristas[vi][vf]=infinto;
    }

    @Override
    public A obtArista(int vi, int vf) {
        //Se aplica casting porque se devuelve un objeto por lo cual se uso un casting generico (A)
        return (A)aristas[vi][vf];
    }

    @Override
    public int orden() {
        return vertices.size();
    }

    @Override
    public A infinito() {
         return infinto;
    }

    @Override
    public ArrayList<V> Sucesores(int vi) {
        ArrayList<V> suc=new ArrayList<>();
        for (int i = 0; i < orden(); i++) {
            if(aristas[vi][i]!=infinto && i!= vi){
                suc.add(obtener(i));
            }
            
        }
        return suc;
    }

    /**
     * @return the vertices
     */
    public ArrayList<V> getVertices() {
        return vertices;
    }

    /**
     * @param vertices the vertices to set
     */
    public void setVertices(ArrayList<V> vertices) {
        this.vertices = vertices;
    }

    /**
     * @return the aristas
     */
    public Object[][] getAristas() {
        return aristas;
    }

    /**
     * @param aristas the aristas to set
     */
    public void setAristas(Object[][] aristas) {
        this.aristas = aristas;
    }

    /**
     * @return the infinto
     */
    public A getInfinto() {
        return infinto;
    }

    /**
     * @param infinto the infinto to set
     */
  
   
    
}
