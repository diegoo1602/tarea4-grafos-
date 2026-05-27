package gt.umg.prog3.tarea4;

import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/**
 * Javadoc: Controlador REST que expone la red y algoritmos de grafos (Ejercicios 1 y 2).
 */
@RestController
@RequestMapping("/api/grafos")
public class GrafoController {

    private final GrafoRed grafoRed;
    private final GrafoService grafoService;

    public GrafoController(GrafoRed grafoRed, GrafoService grafoService) {
        this.grafoRed = grafoRed;
        this.grafoService = grafoService;
    }

    @PostConstruct
    public void inicializarRedCiudades() {
        // Registrar la ciudad aislada del Ejercicio 3
        grafoRed.agregarCiudad("Cobán");

        // Registrar las conexiones de la red vial corregidas
        grafoRed.agregarCarretera("Guatemala", "Antigua", 45);
        grafoRed.agregarCarretera("Guatemala", "Chimaltenango", 54);
        grafoRed.agregarCarretera("Chimaltenango", "Antigua", 20);
        grafoRed.agregarCarretera("Guatemala", "Escuintla", 60);
        grafoRed.agregarCarretera("Escuintla", "Antigua", 52);
        grafoRed.agregarCarretera("Guatemala", "Amatitlán", 28);
        grafoRed.agregarCarretera("Amatitlán", "Escuintla", 38);
    }

    @GetMapping("/red-ciudades")
    public ResponseEntity<Map<String, List<RutaVecino>>> obtenerRedCiudades() {
        return ResponseEntity.ok(grafoRed.obtenerGrafoCompleto());
    }

    @PostMapping("/ciudades")
    public ResponseEntity<String> agregarNuevaCiudad(@RequestParam String nombre) {
        grafoRed.agregarCiudad(nombre);
        return ResponseEntity.ok("Ciudad '" + nombre + "' agregada con exito.");
    }

    @GetMapping("/bfs")
    public ResponseEntity<ResultadoRecorrido> obtenerBFS(@RequestParam String inicio) {
        List<String> ordenVisita = grafoService.bfs(inicio);
        return ResponseEntity.ok(new ResultadoRecorrido(inicio, ordenVisita));
    }

    @GetMapping("/dfs")
    public ResponseEntity<ResultadoRecorrido> obtenerDFS(@RequestParam String inicio) {
        List<String> ordenVisita = grafoService.dfs(inicio);
        return ResponseEntity.ok(new ResultadoRecorrido(inicio, ordenVisita));
    }

    @GetMapping("/componentes-conexas")
    public ResponseEntity<Integer> obtenerComponentesConexas() {
        return ResponseEntity.ok(grafoService.contarComponentesConexas());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> manejarDuplicados(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String> manejarNoEncontrado(NoSuchElementException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}