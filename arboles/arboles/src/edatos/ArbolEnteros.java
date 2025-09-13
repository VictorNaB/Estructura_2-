/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edatos;

/**
 *
 * @author Anderson
 */
public class ArbolEnteros {
    private Nodo<Integer> raiz; //Es nodo Integer de momento porque estamos trabajando con enteros. Después aprendemos con genéricos.
    
    public Nodo<Integer> crearArbol(){ //Creamos el arbol
        raiz=new Nodo<>(2); //Raiz.
        raiz.izq=new Nodo<>(7); //Izquierda de la Raiz.
        raiz.der=new Nodo<>(4); //Derecha de la Raiz.
        raiz.izq.izq=new Nodo<>(6); //Izquierda de la izquierda de la raiz.
        raiz.izq.der=new Nodo<>(9); //Derecha de la izquierda de la raiz.
        raiz.der.der=new Nodo<>(3); //Derecha de la derecha de la raiz.
        
        return raiz; //Retornamos los datos.
    }
    
    //preOrden
    public void preOrden(Nodo<Integer> r){
        if(r!=null){ //Representa cualquier nodo en la raiz.
            //Visito
            System.out.println(" "+r.dato);
            preOrden(r.izq); //Llamamos recursivamente al preOrden.
            preOrden(r.der); //Lo mismo de arriba.
        }
    }
    
    int c=0; //Contador.
    public int peso(Nodo<Integer> r){ //Peso del arbol. Este es ineficiente.
        if(r!=null){
            c++;
            peso(r.izq); //Nos movemos a la izquierda.
            peso(r.der); //Nos movemos a la derecha.
        }
        return c; //Retornamos el contador.
    }
    
    //Este peso es mas elegante y eficiente que el de arriba.
    public int pesoE(Nodo<Integer> r){
        if(r==null){
            return 0;
        }else{
            return 1+pesoE(r.izq)+pesoE(r.der);
        }
    }
    
    //Altura del arbol
    public int altura(Nodo<Integer> r){
        if(r==null){
            return 0;
        }else{
            return 1+Integer.max(altura(r.izq), altura(r.der)); //Esta comparación la hace el Integer.max(a,b). Escoge el máximo entre los dos datos.
        }
    }
    
    //posOrden
    public void postOrden(Nodo<Integer> r){
        if(r!=null){
            //Visito
            postOrden(r.izq);
            postOrden(r.der);
            System.out.println(" "+r.dato);
        }
    }
    
    //inOrden
    public void inOrden(Nodo<Integer> r){
        if(r!=null){
            //Visito
            inOrden(r.izq);
            System.out.println(" "+r.dato);
            inOrden(r.der);
        }
    }
    
    //Sumar todos los datos del arbol.
    int con=0;
    public int sumaDatos(Nodo<Integer> r){
        if(r==null){
            return 0;
        }else{
            return r.dato+sumaDatos(r.izq)+sumaDatos(r.der);
        }
    }
    
    //Get and Set
    /**
     * @return the raiz
     */
    public Nodo<Integer> getRaiz() {
        return raiz;
    }

    /**
     * @param raiz the raiz to set
     */
    public void setRaiz(Nodo<Integer> raiz) {
        this.raiz = raiz;
    }
    
    //26/09/23
    public void insertar(int x){
        Nodo<Integer> nuevo=new Nodo<>(x); //Aquí estamos creando un nuevo arbol.
        if(raiz==null){
            raiz=nuevo;
        }else{
            //insertar(raiz,nuevo); y le damos en crear un nuevo metodo.
            insertar(raiz,nuevo);
        }
    }

    private void insertar(Nodo<Integer> r, Nodo<Integer> nuevo) {
            //Izquierda
        if(nuevo.dato<r.dato){
            if(r.izq==null){
                r.izq=nuevo;
            }else{
                insertar(r.izq, nuevo); //Llamado recursivo para la izquierda.
            }
        }else{
            //Derecha
            if(r.der==null){
                r.der=nuevo;
            }else{
                insertar(r.der,nuevo); //Llamado recursivo para la derecha.
            }
        }
    }

    public void mostrar() { //Esto se creó con lo del método.
        inOrden(raiz); //Llamada al inorden.
    }
    
    public boolean buscar(int x){
        if(raiz==null){
            return false;
        }else{
            return buscar(raiz, x); //Creamos el método.
        }
    }

    private boolean buscar(Nodo<Integer> r, int x) { //Método creado arriba. Cambiamos raiz por r.
        if(r.dato==x){
            return true;
        }else{
            //Si x es menor al dato.
            if(x<r.dato){
                if(r.izq==null){
                    return false;
                }else{
                    return buscar(r.izq, x);
                }
                //Si x es mayor al dato.
            }else{
                if(r.der==null){
                    return false;
                }else{
                    return buscar(r.der, x);
                }
            }
        }
    }
    
    
    //      CLASE 03 AGOSTO
    public void eliminar(int x){
        if(buscar(x)){
            raiz=eliminar(raiz, x);
        }
    }

    private Nodo<Integer> eliminar(Nodo<Integer> r, int x) {
        if(r.dato==x){
            return borrar(r,x);
        }else{
            if(x<r.dato){
                r.izq=eliminar(r.izq, x);
            }else{
                r.der=eliminar(r.der, x);
            }
            return r;
        }
    }

    private Nodo<Integer> borrar(Nodo<Integer> r, int x) {
        if(r.izq==null && r.der==null){ //Una hoja
            return null;
        }else{
            if(r.izq==null){ //Sin hijo izquierdo
                return r.der;
            }else{
                if(r.der==null){ //Sin hijo derecho
                    return r.izq;
                }else{ //Dos hijos
                    int may=mayor(r.izq);
                    r.dato=may;
                    r.izq=eliminar(r.izq, may);
                    return r;
                }
            }
        }
    }

    private int mayor(Nodo<Integer> r) {
        if(r.der==null){
            return r.dato;
        }else{
            return mayor(r.der);
        }
    }
    
}
