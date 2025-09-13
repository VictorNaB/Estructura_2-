/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package logica;


public class Futbolista implements Comparable<Futbolista>{
    private int cedula;
    private String nombre;
    private String posicion;
    private int edad;
    private String numeroCamiseta;

    public Futbolista(int cedula, String nombre, String posicion, int edad, String numeroCamiseta) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.posicion = posicion;
        this.edad = edad;
        this.numeroCamiseta = numeroCamiseta;
    }

    @Override
    public String toString() {
        return "Futbolista{" + "cedula=" + cedula + ", nombre=" + nombre + ", posicion=" + posicion + ", edad=" + edad + ", numeroCamiseta=" + numeroCamiseta + '}';
    }
     
    /**
     * @return the cedula
     */
    public int getCedula() {
        return cedula;
    }

    /**
     * @param cedula the cedula to set
     */
    public void setCedula(int cedula) {
        this.cedula = cedula;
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
     * @return the posicion
     */
    public String getPosicion() {
        return posicion;
    }

    /**
     * @param posicion the posicion to set
     */
    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    /**
     * @return the edad
     */
    public int getEdad() {
        return edad;
    }

    /**
     * @param edad the edad to set
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }

    /**
     * @return the numeroCamiseta
     */
    public String getNumeroCamiseta() {
        return numeroCamiseta;
    }

    /**
     * @param numeroCamiseta the numeroCamiseta to set
     */
    public void setNumeroCamiseta(String numeroCamiseta) {
        this.numeroCamiseta = numeroCamiseta;
    }

    @Override
    public int compareTo(Futbolista o) {
        return this.numeroCamiseta.compareTo(o.getNumeroCamiseta());
    }


    
}
