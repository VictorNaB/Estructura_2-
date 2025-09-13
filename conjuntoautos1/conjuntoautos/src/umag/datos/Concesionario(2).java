/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package umag.datos;

import java.util.ArrayList;

/**
 *
 * @author DOCENTE
 */
public class Concesionario {
    private ArrayList<Auto> autos = new ArrayList<>();
    
    public void addAuto(Auto x){
        autos.add(x);
    }
    //hallé los autos marca MAZDA
    public ArrayList<Auto> hallarMazda(){
        ArrayList<Auto> mazda=new ArrayList<>();
        for (Auto auto : mazda) {
            if(auto.getMarca().equals("MAZDA")){
                mazda.add(auto);
            }
        }
        return mazda;
    }
    
    //listar 
    
    //cantidad
    

    @Override
    public String toString() {
        return "Concesionario{" + "autos=" + autos.toString() + '}';
    }
    
    public float porUltimoModelo(){
        int c=0;
        for (int i = 0; i < autos.size(); i++) {
            Auto ob = autos.get(i);
            if(ob.getModelo()==2025){
                c++;
            }
        }
        return (float) c/autos.size()*100;
    }
    
    public void ordenarCosto(){
        for (int i = 0; i < autos.size(); i++) {
            for (int j = 0; j < autos.size()-1; j++) {
                if(autos.get(j).getCosto()>autos.get(j+1).getCosto()){
                    Auto t= autos.get(j);
                    autos.set(j, autos.get(j+1));
                    autos.set(j+1, t);
                }
                
            }
            
        }
    }

    /**
     * @return the autos
     */
    public ArrayList<Auto> getAutos() {
        return autos;
    }

    /**
     * @param autos the autos to set
     */
    public void setAutos(ArrayList<Auto> autos) {
        this.autos = autos;
    }
    
    
    
}
