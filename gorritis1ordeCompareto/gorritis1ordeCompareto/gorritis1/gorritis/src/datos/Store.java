/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import java.util.Arrays;

/**
 *
 * @author DOCENTE
 */
public class Store {
    private Cap vec[]=new Cap[100];
    private int nc;
    
    public void ordenarPorColor(){
        for (int i = 0; i < nc; i++) {
            for (int j = 0; j < nc-1; j++) {
                //compareTo es > 0 si  x > y osea x.compareTo(y)
                //compareTo es < 0 si  x < y osea x.compareTo(y)
                //compareTo es == 0 si  x == y osea x.compareTo(y)
                if(vec[j].getColor().compareTo(vec[j+1].getColor())>0){
                    Cap t= vec[j];
                    vec[j]=vec[j+1];
                    vec[j+1]=t;
                }
            }
        }
    }
    //burbuja
    public void ordenarCodigo(){
        for (int i = 0; i < nc; i++) {
            for (int j = 0; j < nc-1; j++) {
                if(vec[j].getCode()>vec[j+1].getCode()){
                    Cap t= vec[j];
                    vec[j]=vec[j+1];
                    vec[j+1]=t;
                }
            }
        }
    }

    public void addCap(Cap x){
        vec[nc]=x;
        nc++;
    }

    @Override
    public String toString() {
        return "Store{" + "vec=" + mostrar() + ", nc=" + nc + '}';
    }
    

    /**
     * @return the vec
     */
    public Cap[] getVec() {
        return vec;
    }

    /**
     * @param vec the vec to set
     */
    public void setVec(Cap[] vec) {
        this.vec = vec;
    }

    /**
     * @return the nc
     */
    public int getNc() {
        return nc;
    }

    /**
     * @param nc the nc to set
     */
    public void setNc(int nc) {
        this.nc = nc;
    }

    private String mostrar() {
        String lis="";
        for (int i = 0; i < nc; i++) {
            lis= lis + vec[i].toString()+"\n";
        }
        return lis;
    }

    public Cap hallarMasCara() {
        Cap go=null;
        float mayor=-1;
        for (int i = 0; i < nc; i++) {
            if(vec[i].getPrice()>mayor){
                mayor=vec[i].getPrice();
                go= vec[i];
            }
        }
        return go;
        
    }

    public String listarPorColor(String colorb) {
        String lis="";
        for (int i = 0; i < nc; i++) {
            if(vec[i].getColor().equals(colorb)){
                lis+=" "+vec[i].toString()+"\n";
            }
        }
        return lis;
    }

   
}
