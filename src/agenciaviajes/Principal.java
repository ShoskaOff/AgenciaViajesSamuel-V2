package agenciaviajes;

/**
 *
 * @author samue
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

    // Scanner para leer información desde el teclado
    static Scanner scanner = new Scanner(System.in);

    // Listas del programa
    static ArrayList<persona> personas = new ArrayList<>();
    static ArrayList<PaqueteTuristico> paquetes = new ArrayList<>();

    public static void main(String[] args) {

        // Cargar información inicial
        cargarPersonas();
        cargarPaquetes();

        int opcion;

        do {

            mostrarMenuPrincipal();

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {

                case 1:
                    menuIngresoInformacion();
                    break;

                case 2:
                    realizarCotizacion();
                    break;

                case 3:
                    System.out.println();
                    System.out.println("========================================");
                    System.out.println("     GRACIAS POR USAR LA AGENCIA");
                    System.out.println("========================================");
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println();
                    System.out.println("Opción no válida.");
                    System.out.println("Por favor seleccione una opción del 1 al 3.");
            }

        } while (opcion != 3);

        scanner.close();
    }

    // ==========================================================
    // MENU PRINCIPAL
    // ==========================================================

    public static void mostrarMenuPrincipal() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("        AGENCIA DE VIAJES");
        System.out.println("========================================");
        System.out.println("1. Ingreso de Información");
        System.out.println("2. Cotización de Servicios");
        System.out.println("3. Salir");
        System.out.println("========================================");
    }

    // ==========================================================
    // MENU DE INGRESO DE INFORMACION
    // ==========================================================

    public static void menuIngresoInformacion() {

        int opcion;

        do {

            System.out.println();
            System.out.println("========================================");
            System.out.println("       INGRESO DE INFORMACIÓN");
            System.out.println("========================================");
            System.out.println("1. Personas");
            System.out.println("2. Paquetes");
            System.out.println("3. Volver al menú principal");
            System.out.println("========================================");

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {

                case 1:
                    menuPersonas();
                    break;

                case 2:
                    menuPaquetes();
                    break;

                case 3:
                    System.out.println("Regresando al menú principal...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 3);
    }

    // ==========================================================
    // MENU DE PERSONAS
    // ==========================================================

    public static void menuPersonas() {

        int opcion;

        do {

            System.out.println();
            System.out.println("========================================");
            System.out.println("             PERSONAS");
            System.out.println("========================================");
            System.out.println("1. Registrar Cliente");
            System.out.println("2. Registrar Empleado");
            System.out.println("3. Registrar Guía Turístico");
            System.out.println("4. Mostrar Personas");
            System.out.println("5. Volver");
            System.out.println("========================================");

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {

                case 1:
                    registrarCliente();
                    break;

                case 2:
                    registrarEmpleado();
                    break;

                case 3:
                    registrarGuia();
                    break;

                case 4:
                    mostrarPersonas();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 5);
    }

    // ==========================================================
    // REGISTRAR CLIENTE
    // ==========================================================

    public static void registrarCliente() {

        System.out.println();
        System.out.println("========== REGISTRO DE CLIENTE ==========");

        String nombre = leerTexto("Nombre: ");
        String telefono = leerTexto("Teléfono: ");
        String documento = leerTexto("Documento: ");
        String correo = leerTexto("Correo electrónico: ");

        cliente cliente = new cliente(
                nombre,
                telefono,
                documento,
                correo
        );

        personas.add(cliente);

        System.out.println();
        System.out.println("Cliente registrado correctamente.");
    }

    // ==========================================================
    // REGISTRAR EMPLEADO
    // ==========================================================

    public static void registrarEmpleado() {

        System.out.println();
        System.out.println("========== REGISTRO DE EMPLEADO ==========");

        String nombre = leerTexto("Nombre: ");
        String telefono = leerTexto("Teléfono: ");
        String documento = leerTexto("Documento: ");
        String cargo = leerTexto("Cargo: ");
        double salario = leerDouble("Salario: ");

        empleado empleado = new empleado(
                nombre,
                telefono,
                documento,
                cargo,
                salario
        );

        personas.add(empleado);

        System.out.println();
        System.out.println("Empleado registrado correctamente.");
    }

    // ==========================================================
    // REGISTRAR GUIA
    // ==========================================================

    public static void registrarGuia() {

        System.out.println();
        System.out.println("======= REGISTRO DE GUÍA TURÍSTICO =======");

        String nombre = leerTexto("Nombre: ");
        String telefono = leerTexto("Teléfono: ");
        String documento = leerTexto("Documento: ");
        String idioma = leerTexto("Idioma: ");
        int experiencia = leerEntero("Años de experiencia: ");

        GuiaTuristico guia = new GuiaTuristico(
                nombre,
                telefono,
                documento,
                idioma,
                experiencia
        );

        personas.add(guia);

        System.out.println();
        System.out.println("Guía turístico registrado correctamente.");
    }

    // ==========================================================
    // MOSTRAR PERSONAS
    // ==========================================================

    public static void mostrarPersonas() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("         PERSONAS REGISTRADAS");
        System.out.println("========================================");

        if (personas.isEmpty()) {

            System.out.println("No hay personas registradas.");

            return;
        }

        for (int i = 0; i < personas.size(); i++) {

            persona persona = personas.get(i);

            System.out.println();
            System.out.println("Persona #" + (i + 1));
            System.out.println("Nombre: " + persona.getNombre());
            System.out.println("Teléfono: " + persona.getTelefono());
            System.out.println("Documento: " + persona.getDocumento());

            if (persona instanceof cliente) {

                cliente cliente = (cliente) persona;

                System.out.println("Tipo: Cliente");
                System.out.println("Correo: " + cliente.getCorreo());

            } else if (persona instanceof empleado) {

                empleado empleado = (empleado) persona;

                System.out.println("Tipo: Empleado");
                System.out.println("Cargo: " + empleado.getCargo());
                System.out.println("Salario: $" + empleado.getSalario());

            } else if (persona instanceof GuiaTuristico) {

                GuiaTuristico guia = (GuiaTuristico) persona;

                System.out.println("Tipo: Guía Turístico");
                System.out.println("Idioma: " + guia.getIdioma());
                System.out.println("Experiencia: "
                        + guia.getExperiencia() + " años");
            }

            System.out.println("----------------------------------------");
        }
    }

    // ==========================================================
    // MENU DE PAQUETES
    // ==========================================================

    public static void menuPaquetes() {

        int opcion;

        do {

            System.out.println();
            System.out.println("========================================");
            System.out.println("             PAQUETES");
            System.out.println("========================================");
            System.out.println("1. Registrar Paquete Nacional");
            System.out.println("2. Registrar Paquete Internacional");
            System.out.println("3. Registrar Crucero");
            System.out.println("4. Mostrar Paquetes");
            System.out.println("5. Volver");
            System.out.println("========================================");

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {

                case 1:
                    registrarPaqueteNacional();
                    break;

                case 2:
                    registrarPaqueteInternacional();
                    break;

                case 3:
                    registrarCrucero();
                    break;

                case 4:
                    mostrarPaquetes();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 5);
    }

    // ==========================================================
    // REGISTRAR PAQUETE NACIONAL
    // ==========================================================

    public static void registrarPaqueteNacional() {

        System.out.println();
        System.out.println("===== PAQUETE NACIONAL =====");

        String destino = leerTexto("Destino: ");
        double precio = leerDouble("Precio por persona: ");
        int duracion = leerEntero("Duración en días: ");

        PaqueteNacional paquete = new PaqueteNacional(
                destino,
                precio,
                duracion
        );

        paquetes.add(paquete);

        System.out.println();
        System.out.println("Paquete nacional registrado correctamente.");
    }

    // ==========================================================
    // REGISTRAR PAQUETE INTERNACIONAL
    // ==========================================================

    public static void registrarPaqueteInternacional() {

        System.out.println();
        System.out.println("===== PAQUETE INTERNACIONAL =====");

        String destino = leerTexto("Destino: ");
        double precio = leerDouble("Precio por persona: ");
        int duracion = leerEntero("Duración en días: ");

        PaqueteInternacional paquete = new PaqueteInternacional(
                destino,
                precio,
                duracion
        );

        paquetes.add(paquete);

        System.out.println();
        System.out.println("Paquete internacional registrado correctamente.");
    }

    // ==========================================================
    // REGISTRAR CRUCERO
    // ==========================================================

    public static void registrarCrucero() {

        System.out.println();
        System.out.println("============ CRUCERO ============");

        String destino = leerTexto("Destino: ");
        double precio = leerDouble("Precio por persona: ");
        int duracion = leerEntero("Duración en días: ");

        Crucero crucero = new Crucero(
                destino,
                precio,
                duracion
        );

        paquetes.add(crucero);

        System.out.println();
        System.out.println("Crucero registrado correctamente.");
    }

    // ==========================================================
    // MOSTRAR PAQUETES
    // ==========================================================

    public static void mostrarPaquetes() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("         PAQUETES DISPONIBLES");
        System.out.println("========================================");

        if (paquetes.isEmpty()) {

            System.out.println("No hay paquetes registrados.");

            return;
        }

        for (int i = 0; i < paquetes.size(); i++) {

            PaqueteTuristico paquete = paquetes.get(i);

            System.out.println();
            System.out.println("Paquete #" + (i + 1));
            System.out.println("Destino: " + paquete.getDestino());
            System.out.println("Precio por persona: $"
                    + paquete.getPrecioPorPersona());
            System.out.println("Duración: "
                    + paquete.getDuracion() + " días");

            if (paquete instanceof PaqueteNacional) {

                System.out.println("Tipo: Nacional");

            } else if (paquete instanceof PaqueteInternacional) {

                System.out.println("Tipo: Internacional");

            } else if (paquete instanceof Crucero) {

                System.out.println("Tipo: Crucero");
            }

            System.out.println("----------------------------------------");
        }
    }

    // ==========================================================
    // COTIZACION DE SERVICIOS
    // ==========================================================

    public static void realizarCotizacion() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("       COTIZACIÓN DE SERVICIOS");
        System.out.println("========================================");

        // Buscar clientes
        ArrayList<cliente> clientes = new ArrayList<>();

        for (persona persona : personas) {

            if (persona instanceof cliente) {

                clientes.add((cliente) persona);
            }
        }

        if (clientes.isEmpty()) {

            System.out.println("No hay clientes registrados.");

            return;
        }

        if (paquetes.isEmpty()) {

            System.out.println("No hay paquetes disponibles.");

            return;
        }

        // Mostrar clientes
        System.out.println();
        System.out.println("CLIENTES DISPONIBLES:");

        for (int i = 0; i < clientes.size(); i++) {

            cliente cliente = clientes.get(i);

            System.out.println(
                    (i + 1)
                    + ". "
                    + cliente.getNombre()
                    + " - Teléfono: "
                    + cliente.getTelefono()
            );
        }

        int opcionCliente;

        do {

            opcionCliente = leerEntero(
                    "Seleccione el cliente: "
            );

            if (opcionCliente < 1 || opcionCliente > clientes.size()) {

                System.out.println("Cliente no válido.");

            }

        } while (opcionCliente < 1 || opcionCliente > clientes.size());

        cliente clienteSeleccionado =
                clientes.get(opcionCliente - 1);

        System.out.println();
        System.out.println("Cliente seleccionado:");
        System.out.println("Nombre: "
                + clienteSeleccionado.getNombre());
        System.out.println("Teléfono: "
                + clienteSeleccionado.getTelefono());

        // Mostrar destinos
        System.out.println();
        System.out.println("DESTINOS DISPONIBLES:");

        for (int i = 0; i < paquetes.size(); i++) {

            PaqueteTuristico paquete = paquetes.get(i);

            String tipo = obtenerTipoPaquete(paquete);

            System.out.println(
                    (i + 1)
                    + ". "
                    + paquete.getDestino()
                    + " - "
                    + tipo
                    + " - $"
                    + paquete.getPrecioPorPersona()
                    + " por persona"
            );
        }

        // Seleccionar destino
        int opcionPaquete;

        do {

            opcionPaquete = leerEntero(
                    "Seleccione el destino: "
            );

            if (opcionPaquete < 1
                    || opcionPaquete > paquetes.size()) {

                System.out.println("Destino no válido.");
            }

        } while (opcionPaquete < 1
                || opcionPaquete > paquetes.size());

        PaqueteTuristico paqueteSeleccionado =
                paquetes.get(opcionPaquete - 1);

        // Número de personas
        int cantidadPersonas;

        do {

            cantidadPersonas = leerEntero(
                    "¿Cuántas personas van a viajar? "
            );

            if (cantidadPersonas <= 0) {

                System.out.println(
                        "La cantidad debe ser mayor que cero."
                );
            }

        } while (cantidadPersonas <= 0);

        // Calcular cotización
        double precioPorPersona =
                paqueteSeleccionado.getPrecioPorPersona();

        double precioFinal =
                precioPorPersona * cantidadPersonas;

        // Mostrar resultado
        System.out.println();
        System.out.println("========================================");
        System.out.println("           COTIZACIÓN");
        System.out.println("========================================");
        System.out.println("Cliente: "
                + clienteSeleccionado.getNombre());
        System.out.println("Teléfono: "
                + clienteSeleccionado.getTelefono());
        System.out.println("Destino: "
                + paqueteSeleccionado.getDestino());
        System.out.println("Tipo: "
                + obtenerTipoPaquete(paqueteSeleccionado));
        System.out.println("Duración: "
                + paqueteSeleccionado.getDuracion()
                + " días");
        System.out.println("Personas: "
                + cantidadPersonas);
        System.out.println("Precio por persona: $"
                + precioPorPersona);
        System.out.println("----------------------------------------");
        System.out.println("PRECIO FINAL: $"
                + precioFinal);
        System.out.println("========================================");
    }

    // ==========================================================
    // OBTENER TIPO DE PAQUETE
    // ==========================================================

    public static String obtenerTipoPaquete(
            PaqueteTuristico paquete) {

        if (paquete instanceof PaqueteNacional) {

            return "Nacional";

        } else if (paquete instanceof PaqueteInternacional) {

            return "Internacional";

        } else if (paquete instanceof Crucero) {

            return "Crucero";
        }

        return "Desconocido";
    }

    // ==========================================================
    // DATOS INICIALES DE PERSONAS
    // ==========================================================

    public static void cargarPersonas() {

        cliente cliente1 = new cliente(
                "Samuel Salas",
                "3002444605",
                "1028483045",
                "samuelsalasv06@gmail.com"
        );

        empleado empleado1 = new empleado(
                "Carlos Perez",
                "3109876543",
                "987654321",
                "Asesor de ventas",
                1750000
        );

        GuiaTuristico guia1 = new GuiaTuristico(
                "Laura Gomez",
                "3155555555",
                "456789123",
                "Ingles",
                5
        );

        personas.add(cliente1);
        personas.add(empleado1);
        personas.add(guia1);
    }

    // ==========================================================
    // DATOS INICIALES DE PAQUETES
    // ==========================================================

    public static void cargarPaquetes() {

        PaqueteNacional nacional = new PaqueteNacional(
                "Cartagena",
                800000,
                4
        );

        PaqueteInternacional internacional =
                new PaqueteInternacional(
                        "Madrid",
                        4500000,
                        10
                );

        Crucero crucero = new Crucero(
                "Caribe",
                6000000,
                7
        );

        paquetes.add(nacional);
        paquetes.add(internacional);
        paquetes.add(crucero);
    }

    // ==========================================================
    // METODOS PARA LEER DATOS
    // ==========================================================

    public static String leerTexto(String mensaje) {

        String texto;

        do {

            System.out.print(mensaje);

            texto = scanner.nextLine().trim();

            if (texto.isEmpty()) {

                System.out.println(
                        "El campo no puede estar vacío."
                );
            }

        } while (texto.isEmpty());

        return texto;
    }

    public static int leerEntero(String mensaje) {

        while (true) {

            try {

                System.out.print(mensaje);

                int numero = Integer.parseInt(
                        scanner.nextLine()
                );

                return numero;

            } catch (NumberFormatException e) {

                System.out.println(
                        "Por favor ingrese un número entero válido."
                );
            }
        }
    }

    public static double leerDouble(String mensaje) {

        while (true) {

            try {

                System.out.print(mensaje);

                double numero = Double.parseDouble(
                        scanner.nextLine()
                );

                if (numero < 0) {

                    System.out.println(
                            "El valor no puede ser negativo."
                    );

                } else {

                    return numero;
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Por favor ingrese un número válido."
                );
            }
        }
    }
}