/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package umag.datos;

import java.util.Comparator;

/**
 *
 * @author ESTUDIANTE
 */
public class CostoCompareto implements Comparator<Auto>{

    @Override
    public int compare(Auto t, Auto t1) {
       if(t.getCosto()>t1.getCosto()){
           return 1;
       }else{
           if(t.getCosto()<t1.getCosto()){
               return -1;
           }else{
               return 0;
           }
       }
    }
    
}
