/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package datos.pelicula;

/**
 *
 * @author Estudiante
 */
public class Pelicula {
    private String nombre;
    private String autor;
    private int codigo;
    private int año;

    public Pelicula(String nombre, String autor, int codigo, int año) {
        this.nombre = nombre;
        this.autor = autor;
        this.codigo = codigo;
        this.año = año;
    }

    @Override
    public String toString() {
        return "Pelicula{" + "nombre=" + nombre + ", autor=" + autor + ", codigo=" + codigo + ", a\u00f1o=" + año + '}';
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
     * @return the autor
     */
    public String getAutor() {
        return autor;
    }

    /**
     * @param autor the autor to set
     */
    public void setAutor(String autor) {
        this.autor = autor;
    }

    /**
     * @return the codigo
     */
    public int getCodigo() {
        return codigo;
    }

    /**
     * @param codigo the codigo to set
     */
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    /**
     * @return the año
     */
    public int getAño() {
        return año;
    }

    /**
     * @param año the año to set
     */
    public void setAño(int año) {
        this.año = año;
    }

    void addPeli(Pelicula ci) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
    
    
   
    
}
