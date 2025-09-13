/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recorridos;
import datos.Grafo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import datos.Capitales;
import java.util.List;

/**
 *
 * @author victo
 */

    public class Dfs {
    private Grafo<Capitales, Integer> g;
    private HashSet<Capitales> visitados;
    private final List<String> recorrido; 

    public Dfs(Grafo<Capitales, Integer> g, HashSet<Capitales> visitados, int v) {
        this.g = g;
        this.visitados = visitados;
        this.recorrido = new ArrayList<>();
        profundidad(v);
    }

    private void profundidad(int v) {
        Capitales actual = g.obtvertices(v);
        visitados.add(actual);
        recorrido.add(actual.getCapital());
        List<Capitales> sucesores = g.Sucesores(v);
        for (Capitales sucesor : sucesores) {
            if (!visitados.contains(sucesor)) {
                profundidad(posicion(sucesor));
            }
        }
    }

    private int posicion(Capitales sucesores) {
        for (int i = 0; i < g.orden(); i++) {
            if (sucesores.equals(g.obtvertices(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public String toString() {
        return String.join(" -> ", recorrido); 
    }
}
