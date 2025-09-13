/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Empleados;

import Datos.Nodo;

/**
 *
 * @author victo
 */
public class Arbolempleados {
    public Nodo<Empleados>raiz;
    
    public void postorden(Nodo<Empleados>r){
        if(r!=null){
            postorden(r.izq);
            postorden(r.der);
            System.out.println(""+ r.dato.getNombre());
        }
        
    }
    
    public void insertar(Empleados x){
        Nodo<Empleados>nuevo=new Nodo<>(x);
        if(raiz==null){
            raiz=nuevo;
        }else{
            insertar(raiz,nuevo);
        }         
           
        }
    private void insertar(Nodo<Empleados> r, Nodo<Empleados> nuevo) {
        if (nuevo.dato.compareTo(r.dato) < 0) {
            if (r.izq == null) {
                r.izq = nuevo;
            } else {
                insertar(r.izq, nuevo);
            }
        } else {
            if (r.der == null) {
                r.der = nuevo;
            } else {
                insertar(r.der, nuevo);
            }
        }
        
            
        }

    public Nodo<Empleados> mayor(Nodo<Empleados>r){
       
        if(r==null){
            return null;
        }else{
            Nodo<Empleados> mayorsalario=r;
            int salariomax=r.dato.getSalario();
            
            mayor(r.izq);
            mayor(r.der);
            if(r.izq!=null && r.dato.getSalario()>salariomax){
                mayorsalario=r.izq;
            
            }
            if(r.der!=null && r.dato.getSalario()>salariomax){
                mayorsalario=r.der;
                }
        return mayorsalario;
    }
            
            
        }
    
        
    public void mostrar(){
        postorden(raiz);
    }    
        
        
        
        
       
}
