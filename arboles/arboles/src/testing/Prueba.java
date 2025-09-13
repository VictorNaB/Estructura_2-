/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testing;

import edatos.ArbolEnteros;
import edatos.Nodo;

/**
 *
 * @author Anderson
 */
public class Prueba {
    public static void main(String[] args) {
        ArbolEnteros arbol=new ArbolEnteros(); //Este lo dejamos igual.
        
        //Clase 26/09/23
        arbol.insertar(10);
        arbol.insertar(9);
        arbol.insertar(3);
        arbol.insertar(14);
        arbol.insertar(2);
        
        arbol.mostrar(); //Creamos el método.
        System.out.println("\nBuscando en el arbol: "+arbol.buscar(2));
        
        arbol.eliminar(10);
        System.out.println("\nDespues de borrar");
        arbol.mostrar();
        
        //Hasta aquí la clase del 26/09/23
        
        
        //arbol.crearArbol(); y esperamos a que cree una variable de retorno
        //Nodo<Integer> crearArbol = arbol.crearArbol(); Saldrá esto y el crearArbol lo cambiamos a raiz.
        
             
        //A partir de aquí es la clase anterior 
        
//        Nodo<Integer> raiz = arbol.crearArbol();
//        
//        System.out.println("preOrden"); 
//        arbol.preOrden(raiz);//Llamamos a la función preOrden.
//        
//        System.out.println("\nEl peso es: "+arbol.peso(raiz));
//        
//        System.out.println("\nEl peso elegante es: "+arbol.pesoE(raiz));
//        
//        System.out.println("\nLa altura del arbol es: "+arbol.altura(raiz));
//        
//        System.out.println("\npostOrden");
//        arbol.postOrden(raiz);
//        
//        System.out.println("\ninOrden");
//        arbol.inOrden(raiz);
//        
//        System.out.println("\nLa suma de todos los datos: "+arbol.sumaDatos(raiz));
    }
}
