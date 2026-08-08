package agenciaviajes;

/**
 *
 * @author samue
 */
public class GuiaTuristico extends persona {

    private String idioma;
    private int experiencia;

    public GuiaTuristico(String nombre, String telefono, String documento,
                         String idioma, int experiencia) {

        super(nombre, telefono, documento);

        this.idioma = idioma;
        this.experiencia = experiencia;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public int getExperiencia() {
        return experiencia;
    }

    public void setExperiencia(int experiencia) {
        this.experiencia = experiencia;
    }
}