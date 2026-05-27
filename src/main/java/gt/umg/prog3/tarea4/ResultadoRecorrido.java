package gt.umg.prog3.tarea4;

import java.util.List;

/**
 * Javadoc: DTO que representa la respuesta requerida para los recorridos BFS y DFS.
 */
public class ResultadoRecorrido {
    private String ciudadInicio;
    private List<String> ordenVisita;
    private int totalVisitadas;

    public ResultadoRecorrido(String ciudadInicio, List<String> ordenVisita) {
        this.ciudadInicio = ciudadInicio;
        this.ordenVisita = ordenVisita;
        this.totalVisitadas = ordenVisita.size();
    }

    // Getters y Setters
    public String getCiudadInicio() { return ciudadInicio; }
    public void setCiudadInicio(String ciudadInicio) { this.ciudadInicio = ciudadInicio; }
    public List<String> getOrdenVisita() { return ordenVisita; }
    public void setOrdenVisita(List<String> ordenVisita) { this.ordenVisita = ordenVisita; }
    public int getTotalVisitadas() { return totalVisitadas; }
    public void setTotalVisitadas(int totalVisitadas) { this.totalVisitadas = totalVisitadas; }
}