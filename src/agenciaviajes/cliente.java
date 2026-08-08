package agenciaviajes;

/**
 *
 * @author samue
 */
public class cliente extends persona {

    private String correo;

    public cliente(String nombre, String telefono, String documento, String correo) {
        super(nombre, telefono, documento);
        this.correo = correo;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}