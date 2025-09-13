/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Estudiante
 */
public class ArbolEmpleados<E> {
    
    private Nodo<Empleados>raiz;

    /**
     * @return the raiz
     */
    public Nodo<Empleados> getRaiz() {
        return raiz;
    }

     public void Insertar(Empleados x){
        Nodo<Empleados> nuevo = new Nodo<>(x);
        if(raiz==null){
            raiz=nuevo;
        }else{
            Insertar(raiz,nuevo);
        }
    }
     
    private void Insertar(Nodo<Empleados> r, Nodo<Empleados> nuevo){
        if(nuevo.dato.getNombre().compareTo(r.dato.getNombre())<0){
            if(r.izq==null){
                r.izq=nuevo;
            }else{
                Insertar(r.izq,nuevo);
            }
        }else{//Mayor o igual
            if(r.der==null){
                r.der=nuevo;
            }else{
                Insertar(r.der,nuevo);
            }
        }
    }
    
    public boolean BuscarPorNombre(String x){
        if(raiz==null){
            return false;
        }else{
            return BuscarPorNombre(raiz,x);
        }
    }
    
    private boolean BuscarPorNombre(Nodo<Empleados> r, String x) {
       if(r.dato.getNombre().compareTo(r.dato.getNombre())==0){
            return true;
        }else{
            if(r.dato.getNombre().compareTo(r.dato.getNombre())>0){
                if(r.izq==null)
                    return false;
                else
                    return BuscarPorNombre(r.izq, x);
            }else{//mayor
                if(r.der==null)
                    return false;
                else
                    return BuscarPorNombre(r.der, x);
            }
        }
    }
    
    public void eliminarPorNombre(String nombre) {
      raiz = eliminar(raiz, nombre);
    }

    private Nodo<Empleados> eliminar(Nodo<Empleados> nodo, String nombre) {
       if (nodo == null){
        return null;
       }
    if(nombre.equals(nodo.dato.getNombre())) {
        if (nodo.izq == null) {
            return nodo.der;
        }else if (nodo.der == null) {
            return nodo.izq;
        }else{
            Nodo<Empleados> sucesor = encontrarSucesor(nodo.der);
            nodo.dato = sucesor.dato;
            nodo.der = eliminar(nodo.der, sucesor.dato.getNombre());
            return nodo;
        }
    }else if (nombre.compareTo(nodo.dato.getNombre()) < 0) {
        nodo.izq = eliminar(nodo.izq, nombre);
    }else{
        nodo.der = eliminar(nodo.der, nombre);
    }

    return nodo;
    }

    private Nodo<Empleados> encontrarSucesor(Nodo<Empleados> nodo) {
        Nodo<Empleados>actual = nodo;
        while (actual.izq != null) {
          actual = actual.izq;
        }
        return actual;
    }
    
    public List<Empleados> listarSalarioMayor(int salarioMinimo) {
        List<Empleados> empleados = new ArrayList<>();
        listarSalarioMayor(raiz, salarioMinimo, empleados);
        return empleados;
    }

    private void listarSalarioMayor(Nodo<Empleados> nodo, int salarioMinimo, List<Empleados> lista) {
        if (nodo!=null){
            listarSalarioMayor(nodo.izq, salarioMinimo, lista);
            if (nodo.dato.getSalario()>salarioMinimo) {
                lista.add(nodo.dato);
            }
            listarSalarioMayor(nodo.der, salarioMinimo, lista);
        }
    }

    public String Mostrar() {
        return Inorden((Nodo<Empleados>) raiz);
    }

    private String Inorden(Nodo<Empleados> raiz){
        if(raiz==null){
            return " ";
        }
        return Inorden(raiz.izq)+" "+raiz.dato.toString()+" "+Inorden(raiz.der);
    }
    
    
}
