/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testing;

import datos.ArbolEntero;

/**
 *
 * @author DOCENTE
 */
public class Prueba {
    public static void main(String[] args) {
        ArbolEntero arbol=new ArbolEntero();
//        arbol.crearArbol();
        arbol.insertar(10);
        arbol.insertar(2);
        arbol.insertar(4);
        arbol.insertar(14);
        arbol.insertar(1);
        
        arbol.eliminar(10);
        System.out.println(" "+arbol.mostrar());
        
//        System.out.println("Contar arbol "+arbol.contar());
//        System.out.println(" Suma "+arbol.sumar());
//        System.out.println(" peso elegante "+arbol.pesoE(arbol.getRaiz()));
//        System.out.println(" altura "+arbol.altura(arbol.getRaiz()));
    }
}
