/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import java.io.Serializable;

/**
 *
 * @author victo
 */
public class Capitales implements Serializable{
    private String capital;
    private Aeropuerto Aeropuerto;



    public Capitales(String capital, Aeropuerto Aeropuerto) {
        this.capital = capital;
        this.Aeropuerto = Aeropuerto;
    }

    @Override
    public String toString() {
        return "Capitales{" + "capital=" + capital + ", Aeropuerto=" + Aeropuerto + '}';
    }
    
    

    /**
     * @return the capital
     */
    public String getCapital() {
        return capital;
    }

    /**
     * @param capital the capital to set
     */
    public void setCapital(String capital) {
        this.capital = capital;
    }

   
    public Aeropuerto getAeropuerto() {
        return Aeropuerto;
    }

    /**
     * @param Aeropuerto the Aeropuerto to set
     */
    public void setAeropuerto(Aeropuerto Aeropuerto) {
        this.Aeropuerto = Aeropuerto;
    }
    
    
    
}
