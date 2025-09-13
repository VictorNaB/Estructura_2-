/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ED.util;

/**
 *
 * @author pertu1019
 */
public class Vectores {
    public static void main(String[] args) {
        int vec[]=new int[100];
        int n= 10;
        generarDatos(vec,n);
        mostrar(vec,n);
        //burbuja(vec,n);
        //seleccion(vec,n);
        quicksort(vec,0, n-1);  System.out.println(" ");
        System.out.println("------------------------------------------");
        mostrar(vec,n);

    }

    private static void generarDatos(int[] vec, int n) {
        for (int i = 0; i < n; i++) {
            vec[i] = (int) (Math.random() * 200);
        }
    }

    private static void mostrar(int[] vec, int n) {
         for (int i = 0; i < n; i++) {
             System.out.print(" " + vec[i]);
        }
    }
    /*
    private static void burbuja(int[] vec, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-1; j++) {
                if(vec[j]>vec[j+1]){
                    int t = vec[j];
                    vec[j] = vec[j+1];
                    vec[j+1] = t;
                }
                
            }
            
        }
    }
    
    private static void seleccion(int[] vec, int n) {
        for (int i = 0; i < n; i++) {
            int menor=vec[i];
            int imenor =i;
            for (int j = i+1; j < n; j++) {
                if(vec[j]<menor){
                    menor = vec[j];
                    imenor = j;
                }
            }
            int t = vec[i];
            vec[i] = vec[imenor];
            vec[imenor] = t;
        }
    }
    */
    private static void quicksort(int[] vec, int ini, int fin) {
        int p = vec[(fin + ini)/2];
        int i = ini;
        int j = fin;
        while(i<=j){
           while(vec[i]<p){ 
               i++;
           }
           while(vec[j]>p){ 
               j--;
           }
           if(i<=j){
                int t = vec[i];
                vec[i] = vec[j];
                vec[j] = t;
                i++;
                j--;
           }
        }
        if(j>ini){
            quicksort(vec, ini, j);
        }
        if(i<fin){
            quicksort(vec, i, fin);
        }
    }   
}
