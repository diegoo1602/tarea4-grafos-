package gt.umg.prog3.tarea4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

/**
 * Javadoc: Pruebas unitarias para la red vial y algoritmos BFS/DFS (Ejercicios 1 y 2).
 */
public class GrafoRedTest {

    private GrafoRed grafo;
    private GrafoService servicio;

    @BeforeEach
    public void setUp() {
        grafo = new GrafoRed();
        servicio = new GrafoService(grafo);
        
        // Registrar primero la ciudad aislada requerida en el Ejercicio 3
        grafo.agregarCiudad("Cobán");
        
        // Registrar las carreteras que conectan a las otras 5 ciudades
        grafo.agregarCarretera("Guatemala", "Antigua", 45);
        grafo.agregarCarretera("Guatemala", "Chimaltenango", 54);
        grafo.agregarCarretera("Chimaltenango", "Antigua", 20);
        grafo.agregarCarretera("Guatemala", "Escuintla", 60);
        grafo.agregarCarretera("Escuintla", "Antigua", 52);
        grafo.agregarCarretera("Guatemala", "Amatitlán", 28);
        grafo.agregarCarretera("Amatitlán", "Escuintla", 38);
    }

    @Test
    public void testEstructuraRedCiudades() {
        // Ahora sí sumarán exactamente 6 ciudades (Las 5 conectadas + Cobán)
        assertEquals(6, grafo.contarCiudades());
        assertEquals(7, grafo.contarCarreteras());
    }

    @Test
    public void testRecorridosViales() {
        // El recorrido BFS desde Guatemala debe encontrar las 5 ciudades interconectadas
        List<String> resultadoBFS = servicio.bfs("Guatemala");
        assertNotNull(resultadoBFS);
        assertEquals(5, resultadoBFS.size());
        assertEquals("Guatemala", resultadoBFS.get(0));

        // El recorrido DFS desde Guatemala también debe encontrar las 5 ciudades interconectadas
        List<String> resultadoDFS = servicio.dfs("Guatemala");
        assertNotNull(resultadoDFS);
        assertEquals(5, resultadoDFS.size());
    }

    @Test
    public void testComponentesConexas() {
        // Al estar Cobán aislada, tenemos 2 componentes conexas
        assertEquals(2, servicio.contarComponentesConexas());
    }
}