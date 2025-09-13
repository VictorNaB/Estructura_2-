/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Datos;

import java.util.ArrayList;

/**
 *
 * @author Estudiante
 */
public interface Grafos<V ,A> {
    void insertar(V x);
    V obtener(int pos);
    void inArista(int Vi, int vf, A x);
    void elimArista(int vi,int vf);
    A obtArista(int vi, int vf);
    int orden();
    A infinito();
    ArrayList<V> Sucesores(int vi);
}
