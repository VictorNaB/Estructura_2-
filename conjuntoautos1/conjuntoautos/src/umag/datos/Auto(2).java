/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package umag.datos;

/**
 *
 * @author DOCENTE
 */
public class Auto implements Comparable<Auto>{
    private String placa;
    private String marca;
    private int modelo;
    private float costo;

    public Auto(String placa, String marca, int modelo, float costo) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.costo = costo;
    }

    public Auto() {
    }

    @Override
    public String toString() {
        return "Auto{" + "placa=" + placa + ", marca=" + marca + ", modelo=" + modelo + ", costo=" + costo + '}';
    }

    
    

    /**
     * @return the placa
     */
    public String getPlaca() {
        return placa;
    }

    /**
     * @param placa the placa to set
     */
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    /**
     * @return the marca
     */
    public String getMarca() {
        return marca;
    }

    /**
     * @param marca the marca to set
     */
    public void setMarca(String marca) {
        this.marca = marca;
    }

    /**
     * @return the modelo
     */
    public int getModelo() {
        return modelo;
    }

    /**
     * @param modelo the modelo to set
     */
    public void setModelo(int modelo) {
        this.modelo = modelo;
    }

    /**
     * @return the costo
     */
    public float getCosto() {
        return costo;
    }

    /**
     * @param costo the costo to set
     */
    public void setCosto(float costo) {
        this.costo = costo;
    }

    @Override
    public int compareTo(Auto o) {
       //return this.placa.compareTo(o.getPlaca());
       return this.modelo-o.modelo;
    }
    
}
