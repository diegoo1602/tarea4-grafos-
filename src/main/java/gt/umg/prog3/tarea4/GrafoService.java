package gt.umg.prog3.tarea4;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;
import java.util.Queue;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/**
 * Javadoc: Servicio que implementa algoritmos de busqueda BFS y DFS (Ejercicio 2).
 */
@Service
public class GrafoService {

    private final GrafoRed grafoRed;

    public GrafoService(GrafoRed grafoRed) {
        this.grafoRed = grafoRed;
    }

    public List<String> bfs(String inicio) {
        Map<String, List<RutaVecino>> grafo = grafoRed.obtenerGrafoCompleto();
        if (!grafo.containsKey(inicio)) {
            throw new NoSuchElementException("La ciudad '" + inicio + "' no existe en la red.");
        }

        List<String> visitados = new ArrayList<>();
        Set<String> vistos = new HashSet<>();
        Queue<String> cola = new LinkedList<>();

        cola.offer(inicio);
        vistos.add(inicio);

        while (!cola.isEmpty()) {
            String actual = cola.poll();
            visitados.add(actual);

            for (RutaVecino vecino : grafoRed.obtenerVecinos(actual)) {
                if (!vistos.contains(vecino.getCiudadDestino())) {
                    vistos.add(vecino.getCiudadDestino());
                    cola.offer(vecino.getCiudadDestino());
                }
            }
        }
        return visitados;
    }

    public List<String> dfs(String inicio) {
        Map<String, List<RutaVecino>> grafo = grafoRed.obtenerGrafoCompleto();
        if (!grafo.containsKey(inicio)) {
            throw new NoSuchElementException("La ciudad '" + inicio + "' no existe en la red.");
        }

        List<String> resultado = new ArrayList<>();
        Set<String> visitados = new HashSet<>();
        
        dfsRecursivo(inicio, visitados, resultado);
        return resultado;
    }

    private void dfsRecursivo(String vertice, Set<String> visitados, List<String> resultado) {
        visitados.add(vertice);
        resultado.add(vertice);

        for (RutaVecino vecino : grafoRed.obtenerVecinos(vertice)) {
            if (!visitados.contains(vecino.getCiudadDestino())) {
                dfsRecursivo(vecino.getCiudadDestino(), visitados, resultado);
            }
        }
    }

    public int contarComponentesConexas() {
        Map<String, List<RutaVecino>> grafo = grafoRed.obtenerGrafoCompleto();
        Set<String> visitados = new HashSet<>();
        int componentes = 0;

        for (String ciudad : grafo.keySet()) {
            if (!visitados.contains(ciudad)) {
                componentes++;
                List<String> resultadoComponente = new ArrayList<>();
                dfsRecursivo(ciudad, visitados, resultadoComponente);
            }
        }
        return componentes;
    }
}