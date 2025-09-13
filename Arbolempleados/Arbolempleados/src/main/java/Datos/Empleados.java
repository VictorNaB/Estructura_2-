/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Datos;

/**
 *
 * @author Estudiante
 */
public class Empleados {
    
    private  String Nombre;
    private int edad;
    private int salario;

    @Override
    public String toString() {
        return "Arbolempleados{" + "Nombre=" + Nombre + ", edad=" + edad + ", salario=" + salario + '}';
    }

    public Empleados(String Nombre, int edad, int salario) {
        this.Nombre = Nombre;
        this.edad = edad;
        this.salario = salario;
    }
    
    

    /**
     * @return the Nombre
     */
    public String getNombre() {
        return Nombre;
    }

    /**
     * @param Nombre the Nombre to set
     */
    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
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
    
    
}
