/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package usuario.profesionales;

/**
 *
 * @author Estudiante
 */
public class Profesionales {
        private String Nombre;
        private int Cedula;
        private int edad;
        private float Salario;

    public Profesionales(String Nombre, int Cedula, int edad, float Salario) {
        this.Nombre = Nombre;
        this.Cedula = Cedula;
        this.edad = edad;
        this.Salario = Salario;
    }

    @Override
    public String toString() {
        return "Profesionales{" + "Nombre=" + Nombre + ", Cedula=" + Cedula + ", edad=" + edad + ", Salario=" + Salario + '}';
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
     * @return the Cedula
     */
    public int getCedula() {
        return Cedula;
    }

    /**
     * @param Cedula the Cedula to set
     */
    public void setCedula(int Cedula) {
        this.Cedula = Cedula;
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
     * @return the Salario
     */
    public float getSalario() {
        return Salario;
    }

    /**
     * @param Salario the Salario to set
     */
    public void setSalario(float Salario) {
        this.Salario = Salario;
    }

}

