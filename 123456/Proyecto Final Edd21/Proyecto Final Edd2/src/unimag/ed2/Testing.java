/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package unimag.ed2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.JOptionPane;
/**
 *
 * @author guillermo
 */
public class Testing {
    public static void main(String[] args) {
        menu();

    }
    private static void menu() {
        String men="                        ---------------------Menu-------------------\n nota: Ingrese los nombre de las ciudades con inicial mayuscula y sin tilde"
                + "\n1.Mostrar grafo de precios\n2.Mostrar grafo de distancias\n3Mostar datos de ciudad"
                + "\n4.Consultar costo minimo y recorrida de rutas\n5.Consultar tiempos de de ciudad de origen a rutas directas"
                + "\n6. Mostrar todos los destinos de una ciudad de origen\n7.Mostrar ciudad con mas conexiones directas"
                + "\n8 Aislar Terminar de una ciudad (solo se puede aislar una ciudad a la vez)\n9.Reintegrar Terminar aislado\n10.Salir";
        Grafo<Ciudad,Integer> graDist=crearGraDist();
        Grafo<Ciudad,Integer> graPrecios=crearGrafPrecio();
        
        fin:do{
            int op=Integer.parseInt(JOptionPane.showInputDialog(men));
            switch(op){
                case 1:
                    String mostrar=graPrecios.toString();
                    JOptionPane.showMessageDialog(null,mostrar);
                    break;
                case 2:
                    String mostrar2=graDist.toString();
                    JOptionPane.showMessageDialog(null,mostrar2);
                    break;
                case 3:
                    String ciudad=JOptionPane.showInputDialog("Ingrese Ciudad ");
                    JOptionPane.showMessageDialog(null,informacionCiudad(graDist, ciudad));
                    break;
                case 4:
                    ciudad=JOptionPane.showInputDialog("Ingrese Ciudad de origen");
                    String ciudad2=JOptionPane.showInputDialog("Ingrese Ciudad de destino");
                    JOptionPane.showMessageDialog(null,rutaCostomin(graPrecios, ciudad, ciudad2));
                    break;
                case 5:
                    ciudad=JOptionPane.showInputDialog("Ingrese Ciudad ");
                    JOptionPane.showMessageDialog(null,tiemposDestinos(graDist, ciudad));
                    break;
                case 6:
                    ciudad=JOptionPane.showInputDialog("Ingrese Ciudad ");
                    JOptionPane.showMessageDialog(null,destinosDesde(graDist, ciudad));
                    break;
                case 7:
                    JOptionPane.showMessageDialog(null,masconexiones(graDist));
                    break;
                case 8:
                    ciudad=JOptionPane.showInputDialog("Ingrese Ciudad ");
                    JOptionPane.showMessageDialog(null,aislarTerminal(graDist, graPrecios, ciudad));
                    break;
                case 9:
                    JOptionPane.showMessageDialog(null,reconectarTerminal(graDist, graPrecios));
                    break;
                    
                case 10: break fin;    
            }
            
        }while (true);
    }

    //************************************Ingresar distancias aaqui *************************************************
    private static Grafo<Ciudad, Integer> crearGraDist() {
        Grafo<Ciudad, Integer> grafo=new GrafoDinamico<>();
        ArrayList<Ciudad> ciudades=listaCiudades();
        for (Ciudad ciudade : ciudades) {
            grafo.insVertice(ciudade);
        }
        grafo.insArista(0, 1, 225);
        grafo.insArista(1, 0, 243);
        grafo.insArista(1, 2, 273);
        grafo.insArista(2, 1, 276);
        grafo.insArista(3, 0, 298);
        return grafo;
    }
    //¨************************Insetar aristas de precios aqui *******************************
    private static Grafo<Ciudad, Integer> crearGrafPrecio() {
        Grafo<Ciudad, Integer> grafo=new GrafoDinamico<>();
        ArrayList<Ciudad> ciudades=listaCiudades();
        for (Ciudad ciudade : ciudades) {
            grafo.insVertice(ciudade);
        }
        grafo.insArista(0, 1, 61000);
        grafo.insArista(1, 0, 51000);
        grafo.insArista(1, 2, 86000);
        grafo.insArista(2, 1, 81000);
        grafo.insArista(3, 0, 50000);
        
        return grafo;
    }
        // Ingresar Ciudades por aqui **********************************************************
    private static ArrayList<Ciudad> listaCiudades() {
      ArrayList<Ciudad> ciudads=new ArrayList<>();
      Ciudad santaMarta=new Ciudad("Santa Marta",
              "11°14′10″N 74°12′06″O﻿ / ﻿11.236111111111, -74.201666666667", "Semiárido", 2393.0);
      Ciudad cartagena=new Ciudad("Cartagena"
              , "10°25′25″N 75°31′31″O﻿ / ﻿10.423611111111, -75.525277777778","Semiárido", 609.1);
      Ciudad mompos=new Ciudad("Mompós", "9°14′22″N 74°25′30″O﻿ / ﻿9.2394444444444, -74.425", "Tropical Calido", 645.4);
      Ciudad banco=new Ciudad("El Banco", "9°00′03″N 73°58′28″O﻿ / ﻿9.0008333333333, -73.974444444444"
              , "Tropical Calido", 820);
      Collections.addAll(ciudads,santaMarta,cartagena,mompos,banco);
      return ciudads;
    }
    // requeriminetos
    //punto 1 *********************************************************************************
    public static  String informacionCiudad(Grafo<Ciudad,Integer>gra, String nombre){
        int pos=pocisionciudad(gra,nombre);
        return gra.obtVertice(pos).toString2();
    }
    //punto2**************************************************************************
    public static String rutaCostomin(Grafo<Ciudad,Integer>gra, String ciudadOrigen,String ciudadDestino){
    Floyd flo=new Floyd(gra);
    int f[][]=flo.getF();
    int costo=(f[pocisionciudad(gra, ciudadOrigen)][pocisionciudad(gra, ciudadDestino)]);
    String mensaje="";
    if(costo!=999999){
        mensaje=ciudadOrigen;
        mensaje+=" "+flo.rutaString(pocisionciudad(gra, ciudadOrigen), pocisionciudad(gra, ciudadDestino));
        mensaje+=" "+ciudadDestino;
        mensaje+=" El precio total es "+costo;
  
    }else{
        mensaje="No existe conexion entre estas ciudades";
    }        
    return mensaje ;
    }
    //punto 3************************************************************************************
    private static String tiemposDestinos(Grafo<Ciudad, Integer> grafo, String ciudad) {
        int velocidad =60;
        double tiempo=0.0;
        String mensaje="Tiempos de "+ciudad+" a:";
        List<Ciudad> destinos=grafo.sucesores(pocisionciudad(grafo, ciudad));
        for (Ciudad destino : destinos) {
            mensaje+=" "+destino.toString();
            tiempo=(double)grafo.obtArista(pocisionciudad(grafo, ciudad), pocisionciudad(grafo, destino.toString()))/velocidad;
            mensaje+=" "+tiempo+" Horas";
        }
        return mensaje;
    }
    //punto 4 *************************************************************************************
    private static String destinosDesde(Grafo<Ciudad, Integer> gra, String Ciudad) {
        Recorridos rec=new Recorridos();
        String x =rec.dfs2(gra ,pocisionciudad(gra, Ciudad) );
        return x;
    }
    //punto 5 ***********************************************************************************
    private static String masconexiones(Grafo<Ciudad, Integer> grafo) {
        String mensaje="";
        Ciudad mas=null;
        int conexiones=0;
        for (int i = 0; i < grafo.orden(); i++) {
            if(grafo.sucesores(i).size()>conexiones){
                mas=grafo.obtVertice(i);
                conexiones=grafo.sucesores(i).size();
            }
        }
        mensaje=mas.toString()+" con destino a: ";
        List<Ciudad> destinos=grafo.sucesores(pocisionciudad(grafo, mas.toString()));
        for (Ciudad destino : destinos){
            mensaje+=" "+destino.toString();
        }
        return mensaje;
    }

    
   // punto6*******************************************************************
    
   static int posCiudad=-1;
   static HashMap<Integer,Integer> salidasDist=new HashMap<>();
   static HashMap<Integer,Integer> salidasPrecio=new HashMap<>();
   static HashMap<Integer,Integer> entradasPrecio=new HashMap<>();
   static HashMap<Integer,Integer> entradasDist=new HashMap<>(); 
     private static String aislarTerminal(Grafo<Ciudad, Integer> graDist, Grafo<Ciudad, Integer> graPrecios, String ciudad) {
         if(posCiudad==-1&&pocisionciudad(graDist, ciudad)<graDist.orden()
                 &&pocisionciudad(graPrecios, ciudad)<graPrecios.orden()){
             posCiudad=pocisionciudad(graPrecios, ciudad);
             List<Ciudad> destinos=graDist.sucesores(posCiudad);
             for (Ciudad destino : destinos) {
                 int pos2=pocisionciudad(graDist, destino.toString());
                 salidasDist.put(pos2, graDist.obtArista(posCiudad, pos2));
                 graDist.elimArista(posCiudad, pos2);
                 salidasPrecio.put(pos2, graPrecios.obtArista(posCiudad, pos2));
                 graPrecios.elimArista(posCiudad, pos2);
             }
             for (int i = 0; i < graDist.orden(); i++) {
                 if(graDist.obtArista(i, posCiudad)!=null){
                     entradasDist.put(i,graDist.obtArista(i, posCiudad) );
                     graDist.elimArista(i, posCiudad);
                     entradasPrecio.put(i, graPrecios.obtArista(i, posCiudad));
                     graPrecios.elimArista(i, posCiudad);
                 }
             }
             return "El terminal de la ciudad "+ciudad+" se ha asilado";
         }else{
             return "La ciudad no se puede aislar";
         }
     }
           //punto 7***********************************************************************************************
    private static String reconectarTerminal(Grafo<Ciudad, Integer> graDist, Grafo<Ciudad, Integer> graPrecios) {
        if(posCiudad!=-1){
            int pos=posCiudad;
            posCiudad=-1;
            Set <Integer> salidas= salidasDist.keySet();
            for (Integer salida : salidas) {
                graDist.insArista(pos, salida, salidasDist.get(salida) );
                graPrecios.insArista(pos, salida, salidasPrecio.get(salida) );
            }
            salidasDist.clear();
            salidasPrecio.clear();
            Set <Integer> entradas= entradasDist.keySet();
            for (Integer entrada : entradas) {
                graDist.insArista(entrada, pos, entradasDist.get(entrada));
                graPrecios.insArista(entrada, pos, entradasPrecio.get(entrada));
            }
            entradasDist.clear();
            entradasPrecio.clear();
            
            
            return "Se ha reconectado el terminal de";
        }else{
            return "No hay terminal a reconectar";
        }
    }

   
    public static int pocisionciudad(Grafo<Ciudad, Integer> gra, String nombre) {
        for (int i = 0; i < gra.orden(); i++) {
            if(nombre.equals(gra.obtVertice(i).getNombre())){
                return i;
            }
        }
        return -1;
    }

    


    
    



    


}
