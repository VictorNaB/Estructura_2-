/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package umag.datos;

import java.util.ArrayList;
import java.util.Collections;

/**
 *
 * @author Anderson
 */
public class Requerimientos {

    //************************************ Hacer las distancias aleatorias *************************************************
    
    
    //************************************ Agregamos los Barrios *************************************************
    private static ArrayList<Barrios> listaBarrios(){
        ArrayList<Barrios> zona=new ArrayList<>();
        
/*1*/   Barrios elParque=new Barrios("El Parque", 700, 0);
/*2*/   Barrios elPando=new Barrios("El Pando", 900, 0);
/*3*/   Barrios bonda=new Barrios("Bonda", 1530, 0);
/*4*/   Barrios pantano=new Barrios("Pantano", 634, 0);
/*5*/   Barrios elPinon=new Barrios("El Pinon", 989, 0);
/*6*/   Barrios ciudadEquidad=new Barrios("Ciudad Equidad", 3000, 0);
/*7*/   Barrios chimila1=new Barrios("Chimila1", 1240, 0);
/*8*/   Barrios chimila2=new Barrios("Chimila2", 900, 0);
/*9*/   Barrios chimila3=new Barrios("Chimila3", 1120, 0);
/*10*/  Barrios losLaureles=new Barrios("Los Laureles", 3250, 0);
/*11*/  Barrios ciudadela=new Barrios("Ciudadela", 5470, 0);
/*12*/  Barrios garagoa=new Barrios("Garagoa", 1569, 0);
/*13*/  Barrios timayui=new Barrios("Timayui", 8435, 0);
/*14*/  Barrios cristorey=new Barrios("Cristo Rey", 4980, 0);
/*15*/  Barrios lapaz=new Barrios("La Paz", 7756, 0);
/*16*/  Barrios bastidas=new Barrios("Bastidas", 11070, 0);
/*17*/  Barrios mamatoco=new Barrios("Mamatoco", 7850, 0);
/*18*/  Barrios bavaria=new Barrios("Bavaria", 4659, 0);
/*19*/  Barrios yucal=new Barrios("Yucal", 10034, 0);
/*20*/  Barrios cisne=new Barrios("Cisne", 5930, 0);
        Collections.addAll(zona, elParque, elPando, bonda, pantano, elPinon, ciudadEquidad, chimila1, chimila2, chimila3, losLaureles, ciudadela, garagoa, timayui, cristorey, lapaz, bastidas, mamatoco, bavaria, yucal, cisne);
        return zona;
    }
    
}
