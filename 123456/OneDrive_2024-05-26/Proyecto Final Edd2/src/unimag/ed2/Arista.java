/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package unimag.ed2;

/**
 *
 * @author ESTUDIANTE
 */
class Arista<T> {
    private T sucesor;
    private Object costo;

    public Arista(T sucesor, Object costo) {
        this.sucesor = sucesor;
        this.costo = costo;
    }

    public T getSucesor() {
        return sucesor;
    }

    public void setSucesor(T sucesor) {
        this.sucesor = sucesor;
    }

    public Object getCosto() {
        return costo;
    }

    public void setCosto(Object costo) {
        this.costo = costo;
    }
    
    
}
