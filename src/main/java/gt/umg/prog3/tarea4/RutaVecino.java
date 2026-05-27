package gt.umg.prog3.tarea4;

/**
 * Javadoc: Clase tradicional que representa la conexion hacia una ciudad vecina y su distancia[cite: 15].
 */
public class RutaVecino {
    private String ciudadDestino;
    private int distanciaKm;

    public RutaVecino(String ciudadDestino, int distanciaKm) {
        this.ciudadDestino = ciudadDestino;
        this.distanciaKm = distanciaKm;
    }

    public String getCiudadDestino() {
        return ciudadDestino;
    }

    public void setCiudadDestino(String ciudadDestino) {
        this.ciudadDestino = ciudadDestino;
    }

    public int getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(int distanciaKm) {
        this.distanciaKm = distanciaKm;
    }
}