/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

/**
 *
 * @author DOCENTE
 */
public class ArbolEntero {
    private Nodo<Integer> raiz;

    public Nodo<Integer> getRaiz() {
        return raiz;
    }
    public void insertar(int x){
        Nodo<Integer> nuevo=new Nodo<>(x);
        if(raiz==null)
            raiz=nuevo;
        else
            insertar(raiz,nuevo);
    }
    
    public void crearArbol(){
        raiz= new Nodo<>(10);
        raiz.izq=new Nodo<>(5);
        raiz.der=new Nodo<>(4);
        raiz.izq.izq=new Nodo<>(7);
        raiz.der.der=new Nodo<>(6);
       
    }
    public String mostrar(){
        mos="";
        inorden(raiz);
        return mos;
    }
    // I - R- D
    String mos="";
    private void inorden(Nodo<Integer> r) {
        if(r!=null){
            inorden(r.izq); // izquierda
            // logica negocio
            mos+=" "+r.dato;
            inorden(r.der); //derecha
        }
        
    }
    //peso usando recorrido
    int c;
    public int contar(){
        c=0;
        c=peso(raiz);
        return c;
    }
    private int peso(Nodo<Integer> r) {
        if(r!=null){
            // logica negocio
            c++;
            peso(r.izq); // izquierda
            peso(r.der); //derecha
        }
        return c;
    }
    //
    //Muestres el arbol con posorden elegante
    
    
    //peso elegante
    public int pesoE(Nodo<Integer> r){
        if(r==null)
            return 0;
        else
            return 1+pesoE(r.izq)+pesoE(r.der);
    }
    // altura
    public int altura(Nodo<Integer> r){
        if(r==null)
            return 0;
        else
            return 1+Integer.max(altura(r.izq), altura(r.der));
    }
    ////////////
    //Contar el numero de hojas
    
    
    // 
    // Hallar el mayor de un arbol
    // Hallar nodos no Hoja
    // Contar nodos con 2 hijos
    //Dado un dato X decir si está o no
    // dadsos 2 arboles A y B decir si A esta en B
    //dado un nodo hallar hijos
    // dado nodo hallar sus descendientes
    // Dado hijo hallar su padre
    //////////////
    int sum=0;
    public int sumar() {
        sum=0;
        sum=sumar(raiz);
        return sum;
    }

    private int sumar(Nodo<Integer> r) {
        if(r!=null){
            sum=sum+r.dato;
            sumar(r.izq);
            sumar(r.der);
        }
        return sum;
    }

    private void insertar(Nodo<Integer> r, Nodo<Integer> nuevo) {
        if(nuevo.dato<r.dato){
            if(r.izq==null){
                 r.izq=nuevo;
            }
            else{
               insertar(r.izq, nuevo);  
            }
               
        }else{//mayores iguales
            if(r.der==null){
                 r.der=nuevo;
            }
            else{
                insertar(r.der, nuevo);
            }
                
            
        }
    }

    public boolean buscar(int x){
        if(raiz==null)
            return false;
        else
            return buscar(raiz,x);
    } 

    private boolean buscar(Nodo<Integer> r, int x) {
        if(x==r.dato){
            return true;
        }else{
            if(x<r.dato){
                if(r.izq==null)
                    return false;
                else
                    return buscar(r.izq, x);
            }else{//mayor
                if(r.der==null)
                    return false;
                else
                    return buscar(r.der, x);
            }
        }
    }
    
    
    // hallar el mayor
    public Nodo<Integer> mayor(Nodo<Integer> r){
        if(r.der==null)
            return r;
        else
            return mayor(r.der);
    }
    
    
    public void eliminar(int x){
        if(buscar(x)){
            raiz=eliminar(raiz,x);
        }
    }

    private Nodo<Integer> eliminar(Nodo<Integer> r, int x) {
        if(r.dato==x){
            return borrar(r);
        }else{
            if(x<r.dato){
                r.izq=eliminar(r.izq, x);
            }else{
                r.der=eliminar(r.der, x);
            }
            return r;
        }
        
    }

    private Nodo<Integer> borrar(Nodo<Integer> r) {
        //casos
        if(r.izq==null && r.der==null){
            return null;
        }else{
            if(r.izq==null){
                return r.der;
            }else{
                if(r.der==null){
                    return r.izq;
                }else{// 2 hijos
                    int may= mayor(r.izq).dato;//reemplazo
                    r.dato=may;
                    r.izq=eliminar(r.izq, may);
                    return r;
                }
            }
        }
    }
    
    //crear un arbol binario de futbolistas...
}
