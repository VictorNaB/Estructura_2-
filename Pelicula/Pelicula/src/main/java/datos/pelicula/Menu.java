/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos.pelicula;

import javax.swing.JOptionPane;

/**
 *
 * @author Estudiante
 */
public class Menu {
     public static void main(String[] args) {
        MenuPeli();
    }
    
    private static void MenuPeli(){
        int op;
        String menP = 
        """
        1. Agregar pelicula
        2. Mostrar
        3. Ordenar por nombre
        4. ordenar por codigo
        -------------------------------------------
        Seleccione una opcion""";
        Cine pel = new Cine();
        do { 
           op = Integer.parseInt(JOptionPane.showInputDialog(menP)); 
            switch (op) {
                case 1:
                    String NombrePeli = JOptionPane.showInputDialog("Digite el nombre de la pelicula:");
                    int codigo = Integer.parseInt(JOptionPane.showInputDialog("Digite el codigo de la pelicula:"));
                    int año = Integer.parseInt(JOptionPane.showInputDialog("Digite año de la pelicula:"));
                    String Autor = JOptionPane.showInputDialog("Digite el nombre del autor: : ");
                    Pelicula pe = new Pelicula(NombrePeli,Autor,codigo,año);
                    pel.añadirpeli(pe);
                    JOptionPane.showMessageDialog(null, "Pelicula agregada ");
                    break;
                case 2:
                    
                    JOptionPane.showMessageDialog(null, pel.toString());
                    break;
                default:
            }
            
        } while (op!=5);
    }
}

