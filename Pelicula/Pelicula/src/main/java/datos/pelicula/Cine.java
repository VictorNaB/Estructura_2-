/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos.pelicula;

/**
 *
 * @author Estudiante
 */
public class Cine {
    
    private Pelicula vec[]= new Pelicula[100];
    private int np;

   
    
    
    public void añadirpeli(Pelicula x){
        vec[np]=x;
        np++;
    }
    
    public String mostrardatopeli(int codigo){
        String lis="";
        for (int i = 0; i < np; i++) {
            if(vec[i].getCodigo()==codigo){
                 lis+=vec[i].toString();
                
            }
            
        }     
        return lis;
    }
    
    public void BuscarPorNombre(){
        for(int i = 0; i < np; i++) {
            for (int j = 0; j < np -1; j++) {
                if(vec[j].getNombre().compareTo(vec[j+1].getNombre())>0){
                    Pelicula t = vec[j];
                    vec[j] = vec[j+1];
                    vec[j+1] = t;
                }
            } 
        }
    }
    
    
      public void OrdenarPorCodigo(int ini, int fin ){
        int i = ini;
        int j = fin;
        int p = vec[(fin + ini) / 2].getCodigo();

        while (i <= j) {
            while (vec[i].getCodigo() < p) {
                i++;
        }
            while (vec[j].getCodigo()> p) {
                j--;
        }
        if (i <= j) {
            Pelicula temp = vec[i];
                vec[i] = vec[j];
                vec[j] = temp;
                i++;
                j--;
        }
    }
            if (j > ini) {
                OrdenarPorCodigo(ini, j);
    }
            if (i < fin) {
                OrdenarPorCodigo(i, fin);
    }
  }
    
    
    public void seleccion(){
        for (int i = 0; np < 10; i++) {
            int ime=i;
            for (int j = i+1; j < np; j++) {
                if(vec[i].getAutor().compareTo(vec[j+1].getAutor())>0){
                    vec[j]=vec[j+1];
                    vec[j+1]=vec[j];
                    ime=j;
                }
                
            }
            Pelicula p=vec[i];
            vec[i]=vec[ime];
            vec[ime]=p;
            
        }
        
    }
    
    
    
    
    
   
    
    

    /**
     * @return the vec
     */
    public Pelicula[] getVec() {
        return vec;
    }

    /**
     * @param vec the vec to set
     */
    public void setVec(Pelicula[] vec) {
        this.vec = vec;
    }

    /**
     * @return the np
     */
    public int getNp() {
        return np;
    }

    /**
     * @param np the np to set
     */
    public void setNp(int np) {
        this.np = np;
    }
    
    
    
    
}



