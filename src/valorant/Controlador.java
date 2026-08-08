package valorant;

/**
 *
 * @author samue
 */
public class Controlador extends Agente {

    private String habilidadPrincipal;

    public Controlador(String nombre, String nacionalidad, int edad,
                       String habilidadPrincipal) {

        super(nombre, nacionalidad, edad);

        this.habilidadPrincipal = habilidadPrincipal;
    }

    public String getHabilidadPrincipal() {
        return habilidadPrincipal;
    }

    public void setHabilidadPrincipal(String habilidadPrincipal) {
        this.habilidadPrincipal = habilidadPrincipal;
    }
}