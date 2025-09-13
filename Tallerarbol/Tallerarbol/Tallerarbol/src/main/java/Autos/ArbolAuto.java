/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Autos;

import Datos.Nodo;


/**
 *
 * @author victo
 */
public class ArbolAuto {
    public Nodo<Auto>raiz;
    
    public void postorden(Nodo<Auto>r){
        if(r!=null){
            postorden(r.izq);
            postorden(r.der);
            System.out.println(""+ r.dato.getMarca());
        }
        
    }
    
    public void insertar(Auto x){
        Nodo<Auto>nuevo=new Nodo<>(x);
        if(raiz==null){
            raiz=nuevo;
        }else{
            insertar(raiz,nuevo);
        }         
           
        }
    private void insertar(Nodo<Auto> r, Nodo<Auto> nuevo) {
        if (nuevo.dato.compareTo(r.dato)) {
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
    int c=0;
    private void contarautosnuevos(Nodo<Auto>r){
        if(r==null){
            return;
        }
        c++;
        if(r.dato.getEstado()=="nuevo"){
        } else {
            c++;
        }
        contarautosnuevos(r.izq);
        contarautosnuevos(r.der);
    }
            
            
            
            
             
    
    
    public int calcularporcentajenuevos(Nodo<Auto>r){
        if(r==null){
            return 0;
        } 
        contarautosnuevos(r);
        if(c>0){
          c=c/c*100;  
        }
        return c; 
    }

    
     

            }

