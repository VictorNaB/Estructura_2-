/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package unimag.ed2;

/**
 *
 * @author guillermo
 */
public class Ciudad {
    private String nombre;
    private String coordenadas;
    private String clima;
    private double superficie;

    public Ciudad(String nombre, String coordenadas, String clima, double superficie) {
        this.nombre = nombre;
        this.coordenadas = coordenadas;
        this.clima = clima;
        this.superficie = superficie;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCoordenadas() {
        return coordenadas;
    }

    public String getClima() {
        return clima;
    }

    public double getSuperficie() {
        return superficie;
    }

    @Override
    public String toString() {
        return nombre;
    }
    
    public String toString2() {
        return "Nombre=" + nombre + "\nCoordenadas=" + coordenadas + "\nClima=" + clima + "\nSuperficie=" + superficie + "km2" ;
    }
    
}
