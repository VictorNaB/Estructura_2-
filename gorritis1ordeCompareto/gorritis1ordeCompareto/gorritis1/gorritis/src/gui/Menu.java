/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import datos.Cap;
import datos.Store;
import javax.swing.JOptionPane;

/**
 *
 * @author DOCENTE
 */
public class Menu {
    public static void main(String[] args) {
        menu();
    }

    private static void menu() {
        String men="\n1.Add Cap \n2.List \n3.Most Expensive Cap \n4.Cap List  \n5.Code Sort \n6.Exit";
        // hallar gorras de color x
        // promedio de precios
        // % de gorras marca Acme
        // dado un codigo borra gorra
        // Proyecto de celulares - Hacer lo mismo con más requerimienbtos
        int op;
        Store st=new Store();
        do {            
            op= Integer.parseInt(JOptionPane.showInputDialog(men));
            switch (op) {
                case 1:
                    int code= Integer.parseInt(JOptionPane.showInputDialog("Digita Codigo"));
                    float price = Float.parseFloat(JOptionPane.showInputDialog("Digita precio"));
                    String color= JOptionPane.showInputDialog("Color ");
                    String brand= JOptionPane.showInputDialog("Marca ");
                    Cap ob=new Cap(code, price, color, brand);
                    st.addCap(ob);
                    JOptionPane.showMessageDialog(null, "Gorra agregada ");
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, st.toString());
                    break;
                case 3:
                    Cap gorr= st.hallarMasCara();
                    JOptionPane.showMessageDialog(null, "Más costosa "+gorr.toString());
                    break;
                case 4:
                    String colorb= JOptionPane.showInputDialog("Color s buscar");
                    JOptionPane.showMessageDialog(null, st.listarPorColor(colorb));
                    
                    break;
                case 5:
                    st.ordenarCodigo();
                    break;
                case 6:
                    break;
                default:
                    
            }
        } while (op!=6);
    }
}





