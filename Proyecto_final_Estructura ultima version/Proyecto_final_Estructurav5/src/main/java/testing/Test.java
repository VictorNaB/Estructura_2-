/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testing;
import Cminimos.Floyd;
import Cminimos.Dijkstra;
import datos.Aeropuerto;
import datos.Capitales;
import datos.Grafomulti;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import recorridos.Bfs;
import datos.Grafo;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.Set;
import persistencia.persistencia;
import Cminimos.Floyd2;
import java.util.HashSet;
import recorridos.Dfs;

/**
 *
 * @author victo
 */
public class Test {
    public static void main(String[] args) {
        Grafo<Capitales, Integer> gra = crearGrafo();
        Capitales capital = gra.obtvertices(1);
        System.out.println(capital);
        gra.mostrar();
        Floyd f = new Floyd();
        Floyd2 fi=new Floyd2();
        System.out.println("Caminocorto:"+f.caminoMasCorto(gra, 0, 6));
        System.out.println(""+fi.algoritmoFloyd(gra));
        HashSet<Capitales> visitados = new HashSet<>();
        int Ciudad= buscar("canberra", gra);
        Dfs dfs = new Dfs(gra, visitados, Ciudad);
        JOptionPane.showMessageDialog(null,""+dfs.toString());
        
    }

    private static Grafo<Capitales, Integer> crearGrafo() {
        Grafo<Capitales, Integer> gra = new Grafomulti<>(999999);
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
    
    private static int buscar(String nombreCapital, Grafo<Capitales, Integer> grafo) {
    for (int i = 0; i < grafo.orden(); i++) {
        Capitales capital = grafo.obtvertices(i);
        if (capital.getCapital().equalsIgnoreCase(nombreCapital)) {
            return i;
        }
    }
    return -1;
}

    

    
   

        
        
            
        }