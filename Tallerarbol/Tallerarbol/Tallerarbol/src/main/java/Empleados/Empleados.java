/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Empleados;

/**
 *
 * @author victo
 */
public class Empleados<E> {
    private String nombre;
    private int salario;
    private String edad;

    public Empleados(String nombre, int salario, String edad) {
        this.nombre = nombre;
        this.salario = salario;
        this.edad = edad;
    }
    @Override
    public String toString() {
        return "Empleados{" + "nombre=" + getNombre() + ", salario=" + getSalario() + '}';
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
     * @return the salario
     */
    public int getSalario() {
        return salario;
    }

    /**
     * @param salario the salario to set
     */
    public void setSalario(int salario) {
        this.salario = salario;
    }

    /**
     * @return the edad
     */
    public String getEdad() {
        return edad;
    }

    /**
     * @param edad the edad to set
     */
    public void setEdad(String edad) {
        this.edad = edad;
    }

    int compareTo(Empleados dato) {
        return this.nombre.compareTo(nombre);
            
        }
    
}

