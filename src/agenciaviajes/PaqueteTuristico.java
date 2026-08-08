package agenciaviajes;

/**
 *
 * @author samue
 */
public abstract class PaqueteTuristico {

    private String destino;
    private double precioPorPersona;
    private int duracion;

    public PaqueteTuristico(String destino, double precioPorPersona, int duracion) {
        this.destino = destino;
        this.precioPorPersona = precioPorPersona;
        this.duracion = duracion;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getPrecioPorPersona() {
        return precioPorPersona;
    }

    public void setPrecioPorPersona(double precioPorPersona) {
        this.precioPorPersona = precioPorPersona;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
}