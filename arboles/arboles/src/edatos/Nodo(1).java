/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edatos;

/**
 *
 * @Autores: Anderson Bornachera, Sebastián Martinez y Diego de la Hoz
 */
public class Nodo<E> { //Genericidad del nodo, esto sirve para cualquier tipo de nodos. Se puede colocar cualquier letra, solo mayusculas.
    public E dato; //Se le puede llamar como queramos, debe ser tipo E.
    public Nodo<E> izq; //Guarda datos a la izquierda. Todos los datos en publico para poder manipularlos correctamente.
    public Nodo<E> der; //Guarda datos a la derecha.
    
    //Constructor.
    public Nodo(E dato) { //Esto es una hoja. Solo se crea con el dato porque la parte izquierda y derecha son nulos.
        this.dato = dato;
    }
    
}
