/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package umag.datos;

import java.util.ArrayList;

/**
 *
 * @author Anderson
 */
public class Barrios {
    private String nombre; //Nombre del barrio.
    private int cantidadHab; //Cantidad de habitantes del barrio.
    private int accidentes; //Cantidad de accidentes del barrio.
    private ArrayList<String> historialAccidentes =new ArrayList<>(); //Historial de accidentes.

    public Barrios(String nombre, int cantidadHab, int accidentes) {
        this.nombre = nombre;
        this.cantidadHab = cantidadHab;
        this.accidentes = accidentes;
    }

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the cantidadHab
     */
    public int getCantidadHab() {
        return cantidadHab;
    }

    /**
     * @param cantidadHab the cantidadHab to set
     */
    public void setCantidadHab(int cantidadHab) {
        this.cantidadHab = cantidadHab;
    }

    /**
     * @return the accidentes
     */
    public int getAccidentes() {
        return accidentes;
    }

    /**
     * @param accidentes the accidentes to set
     */
    public void setAccidentes(int accidentes) {
        this.accidentes = accidentes;
    }

    /**
     * @return the historialAccidentes
     */
    public ArrayList<String> getHistorialAccidentes() {
        return historialAccidentes;
    }

    /**
     * @param historialAccidentes the historialAccidentes to set
     */
    public void setHistorialAccidentes(ArrayList<String> historialAccidentes) {
        this.historialAccidentes = historialAccidentes;
    }
    
    @Override
    public String toString() {
        return nombre;
    }

    public String toString2() {
        return "Barrios{" + "Barrio=" + nombre + ", \nCantidad Habitantes=" + cantidadHab + ", \nAccidentes=" + accidentes + ", \nHistorial de Accidentes=" + historialAccidentes + '}';
    }

    
    
    
    
    
}
