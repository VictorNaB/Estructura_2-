/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package umag.datos;

import java.util.Comparator;

/**
 *
 * @author DOCENTE
 */
public class CostoComparator implements Comparator<Auto>{

    @Override
    public int compare(Auto o1, Auto o2) {
       if(o1.getCosto()> o2.getCosto())        {
           return 1;
       }else{
           if(o1.getCosto()<o2.getCosto()){
               return -1;
           }else{
               return 0;
           }
       }
    }
    
}
