/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;
import java.io.Serializable;
import java.util.ArrayList;

/**
 *
 * @author victo
 */
public class Aeropuerto implements Serializable{
    private String aerolinea;
    private int id_avion;

    public Aeropuerto(String aerolinea, int id_avion) {
        this.aerolinea = aerolinea;
        this.id_avion = id_avion;
    }

    @Override
    public String toString() {
        return "Aeropuerto{" + "aerolinea=" + aerolinea + ", id_avion=" + id_avion + '}';
    }
    

    
  

    /**
     * @return the aerolinea
     */
    public String getAerolinea() {
        return aerolinea;
    }

    /**
     * @param aerolinea the aerolinea to set
     */
    public void setAerolinea(String aerolinea) {
        this.aerolinea = aerolinea;
    }

    /**
     * @return the id_avion
     */
    public int getId_avion() {
        return id_avion;
    }

    /**
     * @param id_avion the id_avion to set
     */
    public void setId_avion(int id_avion) {
        this.id_avion = id_avion;
    }

    /**
     * @return the visitados
     */
   

    /**
     * @return the Capitalesvisitadas
     */
    

    /**
     * @return the ciudado_rigen
     */
}
