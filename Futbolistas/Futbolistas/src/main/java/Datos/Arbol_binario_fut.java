/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

/**
 *
 * @author Estudiante
 */
public class Arbol_binario_fut {
    public Nodo<Futbolistas>raiz;
    
    
    
    
    
    public void insertar(Futbolistas x){
        Nodo<Futbolistas> nuevo= new Nodo<>(x);
        if(raiz==null){
            raiz=nuevo;
        }else{
            insertar(raiz,nuevo);
        }
            
        
        
        
    }
    public boolean buscar(int x){
        if(raiz==null)
            return false;
        else
            return buscar(raiz, x);
    }


    private void insertar(Nodo<Futbolistas> r, Nodo<Futbolistas> nuevo) {
       if(nuevo.dato.getNombre().compareTo(r.dato.getNombre())<0){
           if(r.izq==null){
               r.izq=nuevo;
           }else
               insertar(r.izq, nuevo);
       }else{
           if(r.der==null){
               r.der=nuevo;
           }else
               insertar(r.der, nuevo);
       }
    }

    private boolean buscar(Nodo<Futbolistas> r, int x) {
        if(x==r.dato.getCedula()){
            return true;
        }else{
            if(x<r.dato.getCedula()){
                if(r.izq==null){
                    return false;
                }else 
                    return buscar(r.izq, x);
            }else{//
                if(r.der==null){
                    return false;
                }else 
                    return buscar(r.der, x);
                
            }
        }
        
    }

    public Object mostrar() {
       mos="";
       inorden(raiz);
       return mos;
    }
    // I - R- D
    String mos="";
    private void inorden(Nodo<Futbolistas> r) {
        if(r!=null){
            inorden(r.izq); // izquierda
            // logica negocio
            mos+=" "+r.dato;
            inorden(r.der); //derecha
        }
        
    }

    

    
  
}
