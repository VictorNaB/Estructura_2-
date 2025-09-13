/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejecutable;

/**
 *
 * @author Familia Rivera
 */
public class ComboSort {
    static int brechaAct (int gap){
        gap=(gap*10)/13;
       
        if(gap<1){
            return 1;
        }
        return gap;
    }
    
    static void generarDatos(int vec[], int n){
        for (int i = 0; i < n; i++) {
            vec[i] = (int) (Math.random()*200);//esta linea genera un numero de manera aleaoria
        }
    }
   
    static void combSort(int vec[], int n){
        int gap=n;
        int swapped=1;
        while(gap!=1||swapped==1){
            gap=brechaAct(gap);
            swapped=0;
            for (int i = 0; i < n-gap; i++) {
                if(vec[i]>vec[i+gap]){
                    int temp=vec[i];
                   vec[i]=vec[i+gap];
                   vec[i+gap]=temp;
                   swapped = 1;
                }
            }
        }
       
    }
    static void imprimir(int a[], int n){
        for (int i = 0; i < n; i++) {
            System.out.print(a[i]+" ");
        }
    }
    
    public static void main(String[] args) {
        int[]vec=new int [1000];
        int n= 1000;
        generarDatos(vec,n);
        System.out.println("\nAntes de ordenar los datos: ");
        imprimir(vec,n);
        combSort(vec, n);
        System.out.println("\nDespues de ordenar: ");
        imprimir(vec,n);
        System.out.println("\n");
    }
}
  
