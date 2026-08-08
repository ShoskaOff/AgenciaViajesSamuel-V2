
package valorant;

/**
 *
 * @author samue
 */
public class Iniciador extends Agente {

    private String habilidadPrincipal;

    public Iniciador(String nombre, String nacionalidad, int edad,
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