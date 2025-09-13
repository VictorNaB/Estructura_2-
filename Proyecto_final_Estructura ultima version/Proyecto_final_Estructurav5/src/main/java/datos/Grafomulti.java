/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import java.util.ArrayList;

/**
 *
 * @author pertu1019
 */
public class Grafomulti<V,A> implements Grafo<V, A>{
    private NodoV<V, A> ptr;
    private int cantidad = 0;
    private A inf;

    public Grafomulti(A inf) {
        this.inf = inf;
    }
    
    @Override
    public void invertices(V x) {
       NodoV<V, A> nuevo = new NodoV<>(x);
        cantidad++;
        if (ptr == null) {
            ptr = nuevo;
        } else {
            NodoV<V, A> p = ptr;
            while (p.abajo != null) {
                p = p.abajo;
            }
            p.abajo = nuevo;
        }
    }
    
     @Override
      public V obtvertices(int pos) {
      int i=0;
        V verti=null;
        if(pos>=0 && pos<orden()){
            NodoV<V,A> p=ptr;
            while(p!=null){
                if(pos==i){
                    verti=p.dato;break;
                }
                p=p.abajo;
                i++;
            }
        }
        return verti;

 }

    
    @Override
    public void inArista(int Vi, int vf, A x){
      if(Vi>=0 && Vi<orden() && vf<orden() && vf>=0){
            int pos=0;
            NodoV<V,A> p=ptr;
            while(pos!=Vi){
                p=p.abajo;
                pos++;
            }
            V verfinal= obtvertices(vf);
            NodoA<V,A> nuevo=new NodoA<>(verfinal,x);
            if(p.der==null){
                p.der=nuevo;
            }else{
                NodoA<V,A> pp= p.der;
                while(pp.der!=null){
                    pp=pp.der;
                }
                pp.der=nuevo;
            }
        }
    }
    
    
    @Override
    public A obtArista(int Vi, int vf) {
    if(Vi>=0 && Vi<orden() && vf<orden() && vf>=0){
           
            int pos=0;
            NodoV<V,A> p=ptr;
            while(pos!=Vi){
                p=p.abajo;
                pos++;
            }
            if(p.der!=null){
                NodoA<V,A> pp=p.der;
                V este=obtvertices(vf);
                while(pp!=null){
                  if(pp.vertice.equals(este)){
                      return pp.arista;
                  }  
                  pp=pp.der;
                  
                }
            }
        }
        return infinito();    }
    
    @Override
    public void elimArista(int Vi, int vf) {
        NodoV<V, A> p = ptr;
        while (p != null) {
           if(p.dato.equals(Vi)){
            break;
        }
        p = p.abajo;
        }
        if (p != null) {
          NodoA<V, A> anterior = null;
          NodoA<V, A> actual = p.der;
          V verticeFinal = obtvertices(vf);
           while(actual != null) {
            if(actual.vertice.equals(verticeFinal)) {
                if (anterior == null) { // Si es la primera arista
                    p.der = actual.der;
                } else {
                    anterior.der = actual.der;
                }
                return;
            }
            anterior = actual;
            actual = actual.der;
        }
       }
    }



    @Override
    public int orden() {
        return cantidad;
    }

    @Override
    public A infinito() {
        return inf;
    }

    @Override
    public ArrayList<V> Sucesores(int vi) {
     ArrayList<V> suc = new ArrayList<>();
        if (vi >= 0 && vi < orden()) {
            NodoV<V, A> p = ptr;
            int pos = 0;
            while (pos != vi) {
                p = p.abajo;
                pos++;
            }
            NodoA<V, A> q = p.der;
            while (q != null) {
                suc.add(q.vertice);
                q = q.der;
            }
        }
        return suc;
    }
    
    
    
    public void mostrar() {
        NodoV<V, A> p = ptr;
        while (p != null) {
            System.out.print(p.dato + " -> ");
            NodoA<V, A> q = p.der;
            while (q != null) {
                System.out.print(q.vertice + "(" + q.arista + ") ");
                q = q.der;
            }
            System.out.println();
            p = p.abajo;
        }
    }
}
