/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package umag.testing;

import umag.datos.Auto;
import umag.datos.Concesionario;

/**
 *
 * @author DOCENTE
 */
public class Prueba {
    public static void main(String[] args) {
        Concesionario con=new Concesionario();
        con.addAuto(new Auto("xxx123", "MAZDA", 2025, 700000));
        con.addAuto(new Auto("zzz123", "RENAULT", 2020, 50000));
        con.addAuto(new Auto("bbb123", "BMW", 2005, 300000));
        con.addAuto(new Auto("aaa123", "MAZDA", 2012, 1000));
        System.out.println(" "+con.toString());
        con.ordenarCosto();
        System.out.println("Ordenado costo \n"+con.toString());
        
    }
    
}
