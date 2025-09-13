/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Autos;



/**
 *
 * @author victo
 */
public class Auto<A> {
    private A marca;
    private A modelo;
    private A Estado;

    public Auto(A marca, A modelo, A Estado) {
        this.marca = marca;
        this.modelo = modelo;
        this.Estado = Estado;
    }

    @Override
    public String toString() {
        return "Auto{" + "marca=" + getMarca() + ", modelo=" + getModelo() + ", Estado=" + getEstado() + '}';
    }
    

   

    
    
    /**
     * @return the marca
     */
    public A getMarca() {
        return marca;
    }

    /**
     * @param marca the marca to set
     */
    public void setMarca(A marca) {
        this.marca = marca;
    }

    /**
     * @return the modelo
     */
    public A getModelo() {
        return modelo;
    }

    /**
     * @param modelo the modelo to set
     */
    public void setModelo(A modelo) {
        this.modelo = modelo;
    }

    /**
     * @return the Estado
     */
    public A getEstado() {
        return Estado;
    }

    /**
     * @param Estado the Estado to set
     */
    public void setEstado(A Estado) {
        this.Estado = Estado;
    }

    boolean compareTo(Auto dato) {
       return this.getMarca().equals(dato.getMarca());
    }

    
    
    
}
