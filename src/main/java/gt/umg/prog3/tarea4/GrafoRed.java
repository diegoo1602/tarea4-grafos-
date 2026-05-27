package gt.umg.prog3.tarea4;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Javadoc: Componente de servicio que gestiona el grafo de la red de ciudades de Guatemala.
 */
@Service
public class GrafoRed {

    private final Map<String, List<RutaVecino>> adyacencia = new HashMap<>();

    public void agregarCiudad(String ciudad) {
        if (adyacencia.containsKey(ciudad)) {
            throw new IllegalArgumentException("La ciudad '" + ciudad + "' ya existe en la red.");
        }
        adyacencia.put(ciudad, new ArrayList<>());
    }

    public void agregarCarretera(String origen, String destino, int distancia) {
        adyacencia.putIfAbsent(origen, new ArrayList<>());
        adyacencia.putIfAbsent(destino, new ArrayList<>());

        adyacencia.get(origen).add(new RutaVecino(destino, distancia));
        adyacencia.get(destino).add(new RutaVecino(origen, distancia));
    }

    public List<RutaVecino> obtenerVecinos(String ciudad) {
        return adyacencia.getOrDefault(ciudad, Collections.emptyList());
    }

    public Map<String, List<RutaVecino>> obtenerGrafoCompleto() {
        return this.adyacencia;
    }
    
    public int contarCiudades() {
        return adyacencia.size();
    }

    public int contarCarreteras() {
        int totalUniones = 0;
        for (List<RutaVecino> vecinos : adyacencia.values()) {
            totalUniones += vecinos.size();
        }
        return totalUniones / 2;
    }
}