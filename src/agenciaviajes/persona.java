package agenciaviajes;

/**
 *
 * @author samue
 */
public abstract class persona {

    private String nombre;
    private String telefono;
    private String documento;

    public persona(String nombre, String telefono, String documento) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.documento = documento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }
}