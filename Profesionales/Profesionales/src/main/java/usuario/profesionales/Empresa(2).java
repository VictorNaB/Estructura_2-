/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package usuario.profesionales;

/**
 *
 * @author Estudiante
 */
public class Empresa {
    private Profesionales vec[]=new Profesionales[100];
    private  int Np;
    
    
    
    
    public void añadir_profesional(Profesionales x){
        vec[Np]=x;
        Np++;
        
    } 
    
    public void borbuja(){
        for (int i = 0; i < Np; i++) {
            for (int j = 0; j < Np-1; j++) {
                if(vec[j].getNombre().compareTo(vec[j+1].getNombre())>0){// compareto para sacar el mayor cuando hay strings 
                    Profesionales p= vec[j];
                    vec[j]=vec[j+1];
                    vec[j+1]=p;
                    
                    
                }
                
            }
            
        }
              
    }
    public int promedio(){
        int N=0;
        for (int i = 0; i < Np; i++) {
            N+=vec[i].getSalario();
            
            
        }
          return N/Np;
    
 
    }
    
    public float menores(){
        int c=0;
        for (int i = 0; i < Np; i++) {
            c+=vec[i].getEdad()/Np;
           
        }
        return c/Np;
        
    }
    
    public void seleccion(){
        for (int i = 0; Np < 10; i++) {
            float menor=vec[i].getSalario();
            int ime=i;
            for (int j = i+1; j < Np; j++) {
                if(vec[i].getSalario()<menor){
                    menor=vec[i].getSalario();
                    ime=j;
                }
                
            }
            Profesionales p=vec[i];
            vec[i]=vec[ime];
            vec[ime]=p;
            
        }
        
    }
    
    
    /**
     * @return the vec
     */
    public Profesionales[] getVec() {
        return vec;
    }

    @Override
    public String toString() {
        return "Empresa{" + "vec=" + vec + ", Np=" + Np + '}';
    }
    
    /**
     * @param vec the vec to set
     */
    public void setVec(Profesionales[] vec) {
        this.vec = vec;
    }

    /**
     * @return the Np
     */
    public int getNp() {
        return Np;
    }

    /**
     * @param Np the Np to set
     */
    public void setNp(int Np) {
        this.Np = Np;
    }
}
    