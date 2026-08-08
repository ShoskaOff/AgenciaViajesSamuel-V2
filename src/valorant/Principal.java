package valorant;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author samue
 */
public class Principal {

    static Scanner scanner = new Scanner(System.in);

    static ArrayList<Agente> agentes = new ArrayList<>();
    static ArrayList<Arma> armas = new ArrayList<>();

    public static void main(String[] args) {

        cargarAgentes();
        cargarArmas();

        int opcion;

        do {

            mostrarMenuPrincipal();

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {

                case 1:
                    menuIngresoInformacion();
                    break;

                case 2:
                    seleccionarAgente();
                    break;

                case 3:
                    comprarArmamento();
                    break;

                case 4:
                    System.out.println();
                    System.out.println("========================================");
                    System.out.println("       GRACIAS POR JUGAR VALORANT");
                    System.out.println("========================================");
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println();
                    System.out.println("Opción no válida.");
                    System.out.println("Seleccione una opción del 1 al 4.");
            }

        } while (opcion != 4);

        scanner.close();
    }

    // ==========================================================
    // MENU PRINCIPAL
    // ==========================================================

    public static void mostrarMenuPrincipal() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("              VALORANT");
        System.out.println("        GESTOR DE AGENTES");
        System.out.println("========================================");
        System.out.println("1. Ingreso de Información");
        System.out.println("2. Selección de Agente");
        System.out.println("3. Compra de Armamento");
        System.out.println("4. Salir");
        System.out.println("========================================");
    }

    // ==========================================================
    // MENU INGRESO INFORMACION
    // ==========================================================

    public static void menuIngresoInformacion() {

        int opcion;

        do {

            System.out.println();
            System.out.println("========================================");
            System.out.println("       INGRESO DE INFORMACIÓN");
            System.out.println("========================================");
            System.out.println("1. Registrar Agente");
            System.out.println("2. Registrar Arma");
            System.out.println("3. Mostrar Agentes");
            System.out.println("4. Mostrar Armas");
            System.out.println("5. Volver");
            System.out.println("========================================");

            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {

                case 1:
                    registrarAgente();
                    break;

                case 2:
                    registrarArma();
                    break;

                case 3:
                    mostrarAgentes();
                    break;

                case 4:
                    mostrarArmas();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 5);
    }

    // ==========================================================
    // REGISTRAR AGENTE
    // ==========================================================

    public static void registrarAgente() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("          REGISTRAR AGENTE");
        System.out.println("========================================");

        System.out.println("1. Duelista");
        System.out.println("2. Iniciador");
        System.out.println("3. Controlador");

        int tipo = leerEntero("Seleccione el rol: ");

        String nombre = leerTexto("Nombre del agente: ");
        String nacionalidad = leerTexto("Nacionalidad: ");
        int edad = leerEntero("Edad: ");
        String habilidad = leerTexto("Habilidad principal: ");

        switch (tipo) {

            case 1:

                Duelista duelista = new Duelista(
                        nombre,
                        nacionalidad,
                        edad,
                        habilidad
                );

                agentes.add(duelista);

                System.out.println("Duelista registrado correctamente.");

                break;

            case 2:

                Iniciador iniciador = new Iniciador(
                        nombre,
                        nacionalidad,
                        edad,
                        habilidad
                );

                agentes.add(iniciador);

                System.out.println("Iniciador registrado correctamente.");

                break;

            case 3:

                Controlador controlador = new Controlador(
                        nombre,
                        nacionalidad,
                        edad,
                        habilidad
                );

                agentes.add(controlador);

                System.out.println("Controlador registrado correctamente.");

                break;

            default:

                System.out.println("Rol no válido.");
        }
    }

    // ==========================================================
    // MOSTRAR AGENTES
    // ==========================================================

    public static void mostrarAgentes() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("          AGENTES DISPONIBLES");
        System.out.println("========================================");

        if (agentes.isEmpty()) {

            System.out.println("No hay agentes registrados.");

            return;
        }

        for (int i = 0; i < agentes.size(); i++) {

            Agente agente = agentes.get(i);

            System.out.println();
            System.out.println("Agente #" + (i + 1));
            System.out.println("Nombre: " + agente.getNombre());
            System.out.println("Nacionalidad: "
                    + agente.getNacionalidad());
            System.out.println("Edad: " + agente.getEdad());

            if (agente instanceof Duelista) {

                Duelista duelista = (Duelista) agente;

                System.out.println("Rol: Duelista");
                System.out.println("Habilidad principal: "
                        + duelista.getHabilidadPrincipal());

            } else if (agente instanceof Iniciador) {

                Iniciador iniciador = (Iniciador) agente;

                System.out.println("Rol: Iniciador");
                System.out.println("Habilidad principal: "
                        + iniciador.getHabilidadPrincipal());

            } else if (agente instanceof Controlador) {

                Controlador controlador =
                        (Controlador) agente;

                System.out.println("Rol: Controlador");
                System.out.println("Habilidad principal: "
                        + controlador.getHabilidadPrincipal());
            }

            System.out.println("----------------------------------------");
        }
    }

    // ==========================================================
    // REGISTRAR ARMA
    // ==========================================================

    public static void registrarArma() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("            REGISTRAR ARMA");
        System.out.println("========================================");

        System.out.println("1. Fusil");
        System.out.println("2. Subfusil");
        System.out.println("3. Francotirador");

        int tipo = leerEntero("Seleccione la categoría: ");

        String nombre = leerTexto("Nombre del arma: ");
        double precio = leerDouble("Precio en créditos: ");

        switch (tipo) {

            case 1:

                Fusil fusil = new Fusil(
                        nombre,
                        precio
                );

                armas.add(fusil);

                System.out.println("Fusil registrado correctamente.");

                break;

            case 2:

                Subfusil subfusil = new Subfusil(
                        nombre,
                        precio
                );

                armas.add(subfusil);

                System.out.println("Subfusil registrado correctamente.");

                break;

            case 3:

                Francotirador francotirador =
                        new Francotirador(
                                nombre,
                                precio
                        );

                armas.add(francotirador);

                System.out.println(
                        "Francotirador registrado correctamente."
                );

                break;

            default:

                System.out.println("Categoría no válida.");
        }
    }

    // ==========================================================
    // MOSTRAR ARMAS
    // ==========================================================

    public static void mostrarArmas() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("             ARMAMENTO");
        System.out.println("========================================");

        if (armas.isEmpty()) {

            System.out.println("No hay armas registradas.");

            return;
        }

        for (int i = 0; i < armas.size(); i++) {

            Arma arma = armas.get(i);

            System.out.println();
            System.out.println("Arma #" + (i + 1));
            System.out.println("Nombre: " + arma.getNombre());
            System.out.println("Categoría: " + arma.getCategoria());
            System.out.println("Precio: "
                    + arma.getPrecio()
                    + " créditos");

            System.out.println("----------------------------------------");
        }
    }

    // ==========================================================
    // SELECCIONAR AGENTE
    // ==========================================================

    public static void seleccionarAgente() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("         SELECCIÓN DE AGENTE");
        System.out.println("========================================");

        if (agentes.isEmpty()) {

            System.out.println("No hay agentes disponibles.");

            return;
        }

        for (int i = 0; i < agentes.size(); i++) {

            Agente agente = agentes.get(i);

            System.out.println(
                    (i + 1)
                    + ". "
                    + agente.getNombre()
                    + " - "
                    + obtenerRol(agente)
            );
        }

        int opcion;

        do {

            opcion = leerEntero("Seleccione un agente: ");

            if (opcion < 1 || opcion > agentes.size()) {

                System.out.println("Agente no válido.");
            }

        } while (opcion < 1 || opcion > agentes.size());

        Agente seleccionado = agentes.get(opcion - 1);

        System.out.println();
        System.out.println("========================================");
        System.out.println("        AGENTE SELECCIONADO");
        System.out.println("========================================");
        System.out.println("Nombre: "
                + seleccionado.getNombre());
        System.out.println("Rol: "
                + obtenerRol(seleccionado));
        System.out.println("Nacionalidad: "
                + seleccionado.getNacionalidad());
        System.out.println("Edad: "
                + seleccionado.getEdad());

        System.out.println("========================================");
    }

    // ==========================================================
    // COMPRA DE ARMAMENTO
    // ==========================================================

    public static void comprarArmamento() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("         COMPRA DE ARMAMENTO");
        System.out.println("========================================");

        if (agentes.isEmpty()) {

            System.out.println("No hay agentes disponibles.");

            return;
        }

        if (armas.isEmpty()) {

            System.out.println("No hay armas disponibles.");

            return;
        }

        // Seleccionar agente

        System.out.println();
        System.out.println("AGENTES:");

        for (int i = 0; i < agentes.size(); i++) {

            Agente agente = agentes.get(i);

            System.out.println(
                    (i + 1)
                    + ". "
                    + agente.getNombre()
                    + " - "
                    + obtenerRol(agente)
            );
        }

        int opcionAgente;

        do {

            opcionAgente =
                    leerEntero("Seleccione el agente: ");

            if (opcionAgente < 1
                    || opcionAgente > agentes.size()) {

                System.out.println("Agente no válido.");
            }

        } while (opcionAgente < 1
                || opcionAgente > agentes.size());

        Agente agenteSeleccionado =
                agentes.get(opcionAgente - 1);

        // Seleccionar arma

        System.out.println();
        System.out.println("ARMAS DISPONIBLES:");

        for (int i = 0; i < armas.size(); i++) {

            Arma arma = armas.get(i);

            System.out.println(
                    (i + 1)
                    + ". "
                    + arma.getNombre()
                    + " - "
                    + arma.getCategoria()
                    + " - "
                    + arma.getPrecio()
                    + " créditos"
            );
        }

        int opcionArma;

        do {

            opcionArma =
                    leerEntero("Seleccione el arma: ");

            if (opcionArma < 1
                    || opcionArma > armas.size()) {

                System.out.println("Arma no válida.");
            }

        } while (opcionArma < 1
                || opcionArma > armas.size());

        Arma armaSeleccionada =
                armas.get(opcionArma - 1);

        // Cantidad

        int cantidad;

        do {

            cantidad =
                    leerEntero("¿Cuántas unidades desea comprar? ");

            if (cantidad <= 0) {

                System.out.println(
                        "La cantidad debe ser mayor que cero."
                );
            }

        } while (cantidad <= 0);

        // Calcular total

        double precioUnitario =
                armaSeleccionada.getPrecio();

        double precioTotal =
                precioUnitario * cantidad;

        // Mostrar resultado

        System.out.println();
        System.out.println("========================================");
        System.out.println("          RESUMEN DE COMPRA");
        System.out.println("========================================");
        System.out.println("Agente: "
                + agenteSeleccionado.getNombre());
        System.out.println("Rol: "
                + obtenerRol(agenteSeleccionado));
        System.out.println("Arma: "
                + armaSeleccionada.getNombre());
        System.out.println("Categoría: "
                + armaSeleccionada.getCategoria());
        System.out.println("Cantidad: "
                + cantidad);
        System.out.println("Precio unitario: "
                + precioUnitario
                + " créditos");
        System.out.println("----------------------------------------");
        System.out.println("TOTAL: "
                + precioTotal
                + " créditos");
        System.out.println("========================================");
    }

    // ==========================================================
    // OBTENER ROL
    // ==========================================================

    public static String obtenerRol(Agente agente) {

        if (agente instanceof Duelista) {

            return "Duelista";

        } else if (agente instanceof Iniciador) {

            return "Iniciador";

        } else if (agente instanceof Controlador) {

            return "Controlador";
        }

        return "Desconocido";
    }

    // ==========================================================
    // CARGAR AGENTES INICIALES
    // ==========================================================

    public static void cargarAgentes() {

        Duelista duelista = new Duelista(
                "Jett",
                "Corea del Sur",
                20,
                "Vendaval"
        );

        Iniciador iniciador = new Iniciador(
                "Sova",
                "Rusia",
                30,
                "Flecha de reconocimiento"
        );

        Controlador controlador = new Controlador(
                "Omen",
                "Desconocida",
                0,
                "Manto oscuro"
        );

        agentes.add(duelista);
        agentes.add(iniciador);
        agentes.add(controlador);
    }

    // ==========================================================
    // CARGAR ARMAS INICIALES
    // ==========================================================

    public static void cargarArmas() {

        Fusil vandal = new Fusil(
                "Vandal",
                2900
        );

        Subfusil spectre = new Subfusil(
                "Spectre",
                1600
        );

        Francotirador operator = new Francotirador(
                "Operator",
                4700
        );

        armas.add(vandal);
        armas.add(spectre);
        armas.add(operator);
    }

    // ==========================================================
    // LEER TEXTO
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

    // ==========================================================
    // LEER ENTERO
    // ==========================================================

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
                        "Ingrese un número entero válido."
                );
            }
        }
    }

    // ==========================================================
    // LEER DOUBLE
    // ==========================================================

    public static double leerDouble(String mensaje) {

        while (true) {

            try {

                System.out.print(mensaje);

                double numero = Double.parseDouble(
                        scanner.nextLine()
                );

                if (numero < 0) {

                    System.out.println(
                            "El precio no puede ser negativo."
                    );

                } else {

                    return numero;
                }

            } catch (NumberFormatException e) {

                System.out.println(
                        "Ingrese un número válido."
                );
            }
        }
    }
}
