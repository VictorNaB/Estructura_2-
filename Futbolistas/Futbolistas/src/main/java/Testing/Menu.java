/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Testing;

import Datos.Arbol_binario_fut;
import javax.swing.JOptionPane;
import Datos.Futbolistas;
/**
 *
 * @author Estudiante
 */
public class Menu {
    
    public static void main(String[] args) {
        Arbol_binario_fut arbol= new Arbol_binario_fut();
        
        Menufultoblista();
                
        
    }

    private static void Menufultoblista() {
        int op;
        String menufulbo="""
                         1.Agregar fultbolista
                         2. Buscar
                         3.salir
                         """;
        Arbol_binario_fut ful=new Arbol_binario_fut();
        op=Integer.parseInt(JOptionPane.showInputDialog(menufulbo));
            do {            
            switch (op) {
            case 1:
                String nombre=JOptionPane.showInputDialog("Digita el nombre del futbolista\n") ;
                int edad=Integer.parseInt(JOptionPane.showInputDialog("Digita la edad del fultbolista\n"));
                int cedula= Integer.parseInt(JOptionPane.showInputDialog("digite el numero de cedula del usuario:\n"));
                Futbolistas fu=new Futbolistas(nombre, edad, cedula);
                ful.insertar(fu);
                JOptionPane.showMessageDialog(null, "Futbolista agregado");
                break;
            case 2:
               int dato=Integer.parseInt(JOptionPane.showInputDialog("Por favor digite el digite el numero de identificacion a mostrar\n"));
               ful.buscar(dato);
               break;
            case 3:
               JOptionPane.showMessageDialog(null, ful.mostrar());
               break;
            default:
        }
        
    
        } while (op!=4);
            
                
            }
                
    
}
