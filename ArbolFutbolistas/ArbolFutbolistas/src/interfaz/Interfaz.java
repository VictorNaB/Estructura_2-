/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package interfaz;

import logica.ConjuntoDeFutbolistas;
import logica.Futbolista;


public class Interfaz {
    public static void main(String[] args) {
        ConjuntoDeFutbolistas cf = new ConjuntoDeFutbolistas();
        
        cf.addFutbolista(new Futbolista(12, "Jonathan", "Medio Campo", 19, "10"));
        cf.addFutbolista(new Futbolista(15, "Efren", "Delantero", 20, "51"));
        cf.addFutbolista(new Futbolista(06, "Fabian", "Defensa", 32, "09"));
        cf.addFutbolista(new Futbolista(99, "Marlon", "Lateral", 70, "15"));
        
        System.out.println("\nListado de Futbolistas:\n" + cf.listadoDeFutbolistas());
        System.out.println("Futbolista con el numero de camiseta mas alto CF:\n    "+cf.futbolistaConCamisetaMasAlta());
        System.out.println("Futbolista con el numero de camiseta mas alto A:\n    "+cf.mayorArbol());
        System.out.println("\nFutbolista con el numero de camiseta mas bajo CF:\n  "+cf.futbolistaConCamisetaMasBaja());
        System.out.println("Futbolista con el numero de camiseta mas bajo A:\n  "+cf.menorArbol());
    }
}
