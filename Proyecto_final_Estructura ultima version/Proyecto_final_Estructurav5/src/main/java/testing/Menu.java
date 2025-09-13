/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testing;

import Cminimos.Floyd;
import Cminimos.Floyd2;
import datos.Aeropuerto;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.JOptionPane;
import datos.Capitales;
import datos.Grafo;
import datos.Grafomulti;
import java.util.HashSet;
import recorridos.Dfs;

/**
 *
 * @author victo
 */
public class Menu {
    public static void main(String[] args) {
        menu();
    }

    private static void menu() {
        String men= "----------------------------- Sistema De Transporte Aereo --------------------------------"
                + "\nNOTA: Hay algunas funciones que solo son vistas en consola. \n1. Mostrar Capitales. "
                + "\n2.Ruta minima de una ciudad a otra."
                +"\n3.Imprimir matriz"
                + "\n4.obtener vecinos"
                + "\n5.recorrido desde una capital"
                + "\n6.Buscar ciudad "
                + "\n7.Consultar Aeropuerto"
                + "\n8.Salir";
        
        Grafo<Capitales,Integer> gra=crearGrafo();
        HashSet<Capitales> visitados = new HashSet<>();
        Floyd flo=new Floyd();
        Floyd2 fl=new Floyd2();
        fin:do {            
            int op=Integer.parseInt(JOptionPane.showInputDialog(men));
            ArrayList<Capitales> capitales = listaCapitales();
            String[] opciones = capitales.stream().map(Capitales::getCapital).toArray(String[]::new);
            switch (op) {
                case 1:
                    ArrayList<Capitales> mostrar = listaCapitales();
                    StringBuilder capitalesMensaje = new StringBuilder("Capitales:\n");
                    for (Capitales capital : mostrar) {
                        capitalesMensaje.append(capital.getCapital()).append("\n");
                    }
                    JOptionPane.showMessageDialog(null, capitalesMensaje.toString());
                    break;

                case 2:
                    String ciudadorigen = (String) JOptionPane.showInputDialog(null, "Seleccione la ciudad de origen:",
                            "Ciudad de Origen", JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

                    String ciudadestino = (String) JOptionPane.showInputDialog(null, "Seleccione la ciudad de destino:",
                            "Ciudad de Destino", JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

                    int ciudad2 = buscar(ciudadestino, gra);
                    int ciudad = buscar(ciudadorigen, gra);
                    JOptionPane.showMessageDialog(null, flo.caminoMasCorto(gra, ciudad, ciudad2));
                    break;
                    
                case 3:
                    int vertices = gra.orden();
                    long[][] matrizAdyacencia = new long[vertices][vertices];
                    StringBuilder verticesString = new StringBuilder("Vertices adyacendes:\n");

                    matrizAdyacencia = fl.algoritmoFloyd(gra);

                    for (int i = 0; i < vertices; i++) {
                        for (int j = 0; j < vertices; j++) {
                            verticesString.append(matrizAdyacencia[i][j]).append("    ");
                            // System.out.print(matrizAdyacencia[i][j] + "\t");
                        }
                        verticesString.append("\n");
                        //System.out.println();
                    }
                    JOptionPane.showMessageDialog(null, verticesString.toString());
                    break;
                    
                case 4:
                    String capital1 =JOptionPane.showInputDialog("Ingrese el nombre de la capital para la cual desea conocer los vecinos:");
                    List<Capitales> vecinos = obtenerVecinos(gra, capital1);
                    StringBuilder vecinosString = new StringBuilder("Vecinos de "+capital1+": \n");

                    if (vecinos == null){
                        vecinosString.append("No tiene vecinos");
                    } else{
                        for (Capitales capital : vecinos) {
                            vecinosString.append(capital.getCapital()).append("\n");
                        }
                    }
                    JOptionPane.showMessageDialog(null, vecinosString.toString());
                    break;
                    
                case 5:
                    String ciuda = (String) JOptionPane.showInputDialog(null, "Ingrese la ciudad de origen:",
                            "Ciudad de Origen", JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
                    int ciudad1=buscar(ciuda, gra);
                    Dfs dfs = new Dfs(gra, visitados, ciudad1);
                    JOptionPane.showMessageDialog(null, "El recorrido de la capital es:" + dfs.toString());
                       
                    break;

                case 6:
                    String ciudado1rigen=JOptionPane.showInputDialog("Ingrese la ciudad de origen:");
                    int ciudad3=buscar(ciudado1rigen, gra);
                    JOptionPane.showMessageDialog(null, "Se encontro la capital En la posicion:" + ciudad3);
                    
                    break;
                    
                case 7:
                    String Cod=JOptionPane.showInputDialog("Digite el codigo del aeropuerto:");
                    int cod2= Integer.parseInt(Cod);
                    JOptionPane.showMessageDialog(null, consulAeropuerto(gra, cod2));
                   
                    break;
                    
                case 8:
                    break fin;
            }
        } while (true);
    }
    
    
    
   
    //******************************************************    CREAMOS EL GRAFO
    private static Grafo<Capitales, Integer> crearGrafo() {
        Grafo<Capitales, Integer> gra = new Grafomulti<>(99999999);
        ArrayList<Capitales> capitales = listaCapitales();
        for (Capitales capital : capitales) {
            gra.invertices(capital);
        }

        // Conexiones entre las capitales
        gra.inArista(0, 1, 1264); // Madrid con Paris
        gra.inArista(1, 0, 1264); // Paris con Madrid

        gra.inArista(0, 2, 1871); // Madrid con Berlin
        gra.inArista(2, 0, 1871); // Berlin con Madrid

        gra.inArista(0, 3, 5783); // Madrid con Washington, D.C.
        gra.inArista(3, 0, 5783); // Washington, D.C. con Madrid

        gra.inArista(0, 4, 10965); // Madrid con Beijing
        gra.inArista(4, 0, 10965); // Beijing con Madrid

        gra.inArista(1, 2, 1050); // Paris con Berlin
        gra.inArista(2, 1, 1050); // Berlin con Paris

        gra.inArista(1, 3, 6172); // Paris con Washington, D.C.
        gra.inArista(3, 1, 6172); // Washington, D.C. con Paris

        gra.inArista(1, 4, 8200); // Paris con Beijing
        gra.inArista(4, 1, 8200); // Beijing con Paris

        gra.inArista(2, 3, 6593); // Berlin con Washington, D.C.
        gra.inArista(3, 2, 6593); // Washington, D.C. con Berlin

        gra.inArista(2, 4, 7362); // Berlin con Beijing
        gra.inArista(4, 2, 7362); // Beijing con Berlin

        gra.inArista(3, 4, 11206); // Washington, D.C. con Beijing
        gra.inArista(4, 3, 11206); // Beijing con Washington, D.C.

        gra.inArista(3, 5, 3652); // Washington, D.C. con Ottawa
        gra.inArista(5, 3, 3652); // Ottawa con Washington, D.C.

        gra.inArista(4, 5, 10430); // Beijing con Ottawa
        gra.inArista(5, 4, 10430); // Ottawa con Beijing
        gra.inArista(4, 6, 13000); // Beijing con Canberra
        gra.inArista(6, 4, 13000); // Canberra con Beijing

        gra.inArista(5, 6, 15700); // Ottawa con Canberra
        gra.inArista(6, 5, 15700); // Canberra con Ottawa

        return gra;
    }

    private static ArrayList<Capitales> listaCapitales() {
        ArrayList<Capitales> capitales = new ArrayList<>();
        Aeropuerto aeropuerto1 = new Aeropuerto("Viva air", 78236);
        Capitales Madrid = new Capitales("Madrid", aeropuerto1);
        
        Aeropuerto aeropuerto2 = new Aeropuerto("Avianca", 45678);
        Capitales Paris = new Capitales("Paris", aeropuerto2);

        Aeropuerto aeropuerto3 = new Aeropuerto("Avianca", 31468);
        Capitales Berlin = new Capitales("Berlin", aeropuerto3);

        Aeropuerto aeropuerto4 = new Aeropuerto("Avianca", 64215);
        Capitales Washington = new Capitales("Washington, D.C.", aeropuerto4);

        Aeropuerto aeropuerto5 = new Aeropuerto("Avianca", 95236);
        Capitales Beijing = new Capitales("Beijing", aeropuerto5);

        Aeropuerto aeropuerto6 = new Aeropuerto("Avianca", 10235);
        Capitales Ottawa = new Capitales("Ottawa", aeropuerto6);
        
        Aeropuerto aeropuerto7= new Aeropuerto("Avianca", 452348);
        Capitales Canberra=new Capitales("Canberra", aeropuerto7);

        Collections.addAll(capitales, Madrid, Paris, Berlin, Washington, Beijing, Ottawa, Canberra);
        return capitales;
    }
    
    
    
    private static int buscar(String nombreCapital, Grafo<Capitales, Integer> gra) {
    for (int i = 0; i < gra.orden(); i++) {
        Capitales capital = gra.obtvertices(i);
        if (capital.getCapital().equals(nombreCapital)) {
            return i;
        }
    }
    return -1;
}
    private static List<Capitales> obtenerVecinos(Grafo<Capitales, Integer> grafo, String capital1) {
    int cap2=buscar(capital1, grafo);
    if(cap2 < 0 || cap2 >= grafo.orden()) {
        return null;
    }
    Capitales capital = grafo.obtvertices(cap2);
    List<Capitales> vecinos = grafo.Sucesores(cap2);
//    String mensaje = "Vecinos de la capital " + capital.getCapital() + ":\n";
//    for (Capitales vecino : vecinos) {
//        mensaje+= ""+vecino.getCapital()+"\n";
//    }
    return vecinos;
}
    
    public static String consulAeropuerto(Grafo< Capitales,Integer> g, int  cod){
        String lis="";
        for (int i = 0; i < g.orden(); i++) {
            if(g.obtvertices(i).getAeropuerto()!= null){
            if(g.obtvertices(i).getAeropuerto().getId_avion()==cod){
                lis+=g.obtvertices(i).getAeropuerto().toString();
            }
           }
        }return lis;
    }

    
    
        
}

    
    
    
   

