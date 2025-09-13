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
public class PlacaCompareto implements Comparator<Auto>{

    @Override
    public int compare(Auto t, Auto t1) {
        return t.getPlaca().compareTo(t1.getPlaca());
    }
        
    }
         
         
             
  
    

