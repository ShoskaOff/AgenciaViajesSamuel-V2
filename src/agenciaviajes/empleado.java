package agenciaviajes;

/**
 *
 * @author samue
 */
public class empleado extends persona {

    private String cargo;
    private double salario;

    public empleado(String nombre, String telefono, String documento,
                    String cargo, double salario) {

        super(nombre, telefono, documento);

        this.cargo = cargo;
        this.salario = salario;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}