import java.util.List;
import java.util.Scanner;

/**
 * Sistema de Pedidos de Hamburguesas
 * Flujo basado en el diagrama de flujo proporcionado.
 *
 * Menú:
 *   Clásica | Doble Carne | Pollo | BBQ | Vegetariana
 * Tamaños:
 *   Pequeño | Mediano | Grande
 */
public class Main {

    static final String[] TIPOS   = {"Clásica", "Doble Carne", "Pollo", "BBQ", "Vegetariana"};
    static final String[] TAMAÑOS = {"Pequeño", "Mediano", "Grande"};

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SistemaPedidos sistema = new SistemaPedidos();

        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║   SISTEMA DE PEDIDOS - HAMBURGUESERÍA  ║");
        System.out.println("╚══════════════════════════════════╝\n");

        // ── ¿Sistema activo? ────────────────────────────────
        if (!sistema.isSistemaActivo()) {
            System.out.println("El sistema está inactivo. FIN.");
            sc.close();
            return;
        }

        boolean nuevoCiclo = true;

        while (nuevoCiclo) {

            // ── ¿Llega cliente? ──────────────────────────────
            System.out.print("¿Llega un cliente? (s/n): ");
            String llega = sc.nextLine().trim().toLowerCase();

            if (!llega.equals("s")) {
                // No llega cliente — mostrar pedidos y preguntar nuevo ciclo
                sistema.mostrarPedidos();
                nuevoCiclo = preguntarNuevoCiclo(sc, sistema);
                continue;
            }

            // ── Mostrar menú ─────────────────────────────────
            mostrarMenu();

            // ── ¿Selecciona hamburguesa? ─────────────────────
            System.out.print("Selecciona hamburguesa (1-5) o 0 para cancelar: ");
            int opcionTipo = leerEntero(sc);

            if (opcionTipo < 1 || opcionTipo > 5) {
                System.out.println("Sin selección. Volviendo al inicio.\n");
                continue;
            }

            String tipoSeleccionado = TIPOS[opcionTipo - 1];

            // ── Registrar nombre del cliente ─────────────────
            System.out.print("Nombre del cliente: ");
            String nombreCliente = sc.nextLine().trim();

            // ── ¿Agregar queso? ──────────────────────────────
            System.out.print("¿Agregar queso? (s/n): ");
            boolean conQueso = sc.nextLine().trim().equalsIgnoreCase("s");

            // ── ¿Agregar tocineta? ───────────────────────────
            System.out.print("¿Agregar tocineta? (s/n): ");
            boolean conTocineta = sc.nextLine().trim().equalsIgnoreCase("s");

            // ── Seleccionar tamaño ───────────────────────────
            System.out.println("Selecciona tamaño:");
            System.out.println("  1. Pequeño");
            System.out.println("  2. Mediano");
            System.out.println("  3. Grande");
            System.out.print("Opción: ");
            int opcionTamaño = leerEntero(sc);

            if (opcionTamaño < 1 || opcionTamaño > 3) opcionTamaño = 1;
            String tamañoSeleccionado = TAMAÑOS[opcionTamaño - 1];

            // ── Crear objeto Hamburguesa y calcular precio ────
            Hamburguesa pedido = new Hamburguesa(
                tipoSeleccionado, nombreCliente,
                conQueso, conTocineta, tamañoSeleccionado
            );

            // ── Agregar pedido a lista ────────────────────────
            sistema.agregarPedido(pedido);

            // ── ¿Otro cliente? ────────────────────────────────
            System.out.print("\n¿Otro cliente? (s/n): ");
            String otroCliente = sc.nextLine().trim().toLowerCase();

            if (otroCliente.equals("s")) {
                continue; // Volver al inicio del while
            }

            // ── Recorrer lista y mostrar pedidos ─────────────
            sistema.mostrarPedidos();

            // ── ¿Nuevo ciclo? (gestión de pedidos) ───────────
            nuevoCiclo = preguntarNuevoCiclo(sc, sistema);
        }

        System.out.println("\n✅ Sistema cerrado. ¡Hasta luego!");
        sc.close();
    }

    // ─── MENÚ ────────────────────────────────────────────────

    static void mostrarMenu() {
        System.out.println("\n┌─────────────────────────────┐");
        System.out.println("│         MENÚ                │");
        System.out.println("├─────────────────────────────┤");
        System.out.println("│  1. Clásica      - $8.000   │");
        System.out.println("│  2. Doble Carne  - $12.000  │");
        System.out.println("│  3. Pollo        - $10.000  │");
        System.out.println("│  4. BBQ          - $11.000  │");
        System.out.println("│  5. Vegetariana  - $9.000   │");
        System.out.println("├─────────────────────────────┤");
        System.out.println("│  Extras: Queso +$1.500      │");
        System.out.println("│          Tocineta +$2.000   │");
        System.out.println("│  Mediano +$2.000 | Grande +$4.000 │");
        System.out.println("└─────────────────────────────┘\n");
    }

    // ─── NUEVO CICLO / GESTIÓN ────────────────────────────────

    static boolean preguntarNuevoCiclo(Scanner sc, SistemaPedidos sistema) {
        while (true) {
            System.out.println("\n¿Qué deseas hacer?");
            System.out.println("  1. Nuevo ciclo (tomar más pedidos)");
            System.out.println("  2. Editar un pedido");
            System.out.println("  3. Eliminar un pedido");
            System.out.println("  4. Buscar pedidos por cliente");
            System.out.println("  5. Limpiar todos los pedidos");
            System.out.println("  0. Salir");
            System.out.print("Opción: ");
            int op = leerEntero(sc);

            switch (op) {
                case 1:
                    return true; // nuevo ciclo

                case 2:
                    sistema.mostrarPedidos();
                    System.out.print("Índice a editar: ");
                    int idxEdit = leerEntero(sc);
                    System.out.println("Ingresa los nuevos datos:");
                    Hamburguesa nueva = crearHamburguesa(sc);
                    sistema.editarPedido(idxEdit, nueva);
                    break;

                case 3:
                    sistema.mostrarPedidos();
                    System.out.print("Índice a eliminar: ");
                    int idxDel = leerEntero(sc);
                    sistema.eliminarPedido(idxDel);
                    break;

                case 4:
                    System.out.print("Nombre del cliente a buscar: ");
                    String nombre = sc.nextLine().trim();
                    List<Hamburguesa> resultados = sistema.buscarPorCliente(nombre);
                    if (resultados.isEmpty()) {
                        System.out.println("No se encontraron pedidos para: " + nombre);
                    } else {
                        System.out.println("Pedidos de " + nombre + ":");
                        resultados.forEach(System.out::println);
                    }
                    break;

                case 5:
                    sistema.limpiarPedidos();
                    break;

                case 0:
                    return false; // salir

                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    // ─── HELPER: crear hamburguesa desde consola ──────────────

    static Hamburguesa crearHamburguesa(Scanner sc) {
        mostrarMenu();
        System.out.print("Selecciona tipo (1-5): ");
        int t = leerEntero(sc);
        if (t < 1 || t > 5) t = 1;
        String tipo = TIPOS[t - 1];

        System.out.print("Nombre del cliente: ");
        String nombre = sc.nextLine().trim();

        System.out.print("¿Queso? (s/n): ");
        boolean queso = sc.nextLine().trim().equalsIgnoreCase("s");

        System.out.print("¿Tocineta? (s/n): ");
        boolean tocineta = sc.nextLine().trim().equalsIgnoreCase("s");

        System.out.println("Tamaño: 1.Pequeño  2.Mediano  3.Grande");
        System.out.print("Opción: ");
        int tam = leerEntero(sc);
        if (tam < 1 || tam > 3) tam = 1;
        String tamaño = TAMAÑOS[tam - 1];

        return new Hamburguesa(tipo, nombre, queso, tocineta, tamaño);
    }

    // ─── HELPER: leer entero seguro ───────────────────────────

    static int leerEntero(Scanner sc) {
        try {
            String linea = sc.nextLine().trim();
            return Integer.parseInt(linea);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
