/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

/**
 *
 * @author Estudiante
 */
public class Testing {
    public static void main(String[] args) {
        ArbolEmpleados<Empleados> emplea= new ArbolEmpleados<>();
        
        
        emplea.Insertar(new Empleados("Rosa", 20, 30000));
        emplea.Insertar(new Empleados("Roma", 30, 50000));
        System.out.println(""+emplea.Mostrar());
        System.out.println(""+emplea.BuscarPorNombre("rosa"));
        
    }
    
    
    
    
}
