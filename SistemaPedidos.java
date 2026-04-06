import java.util.ArrayList;
import java.util.List;

public class SistemaPedidos {

    private List<Hamburguesa> listaPedidos;
    private boolean sistemaActivo;

    // Constructor
    public SistemaPedidos() {
        this.listaPedidos = new ArrayList<>();
        this.sistemaActivo = true;
    }

    // ─── CRUD ───────────────────────────────────────────────

    /** Agregar pedido a la lista */
    public void agregarPedido(Hamburguesa h) {
        if (h == null) {
            System.out.println("Error: el pedido no puede ser nulo.");
            return;
        }
        listaPedidos.add(h);
        System.out.println("Pedido agregado: " + h);
    }

    /** Mostrar todos los pedidos */
    public void mostrarPedidos() {
        if (listaPedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
            return;
        }
        System.out.println("\n===== LISTA DE PEDIDOS =====");
        for (int i = 0; i < listaPedidos.size(); i++) {
            System.out.println("[" + i + "] " + listaPedidos.get(i));
        }
        System.out.println("============================\n");
    }

    /** Editar un pedido por índice */
    public void editarPedido(int indice, Hamburguesa nueva) {
        if (!indiceValido(indice)) return;
        listaPedidos.set(indice, nueva);
        System.out.println("✏️  Pedido [" + indice + "] actualizado: " + nueva);
    }

    /** Eliminar un pedido por índice */
    public void eliminarPedido(int indice) {
        if (!indiceValido(indice)) return;
        Hamburguesa eliminada = listaPedidos.remove(indice);
        System.out.println("Pedido eliminado: " + eliminada);
    }

    /** Buscar pedidos por nombre de cliente */
    public List<Hamburguesa> buscarPorCliente(String nombre) {
        List<Hamburguesa> resultado = new ArrayList<>();
        for (Hamburguesa h : listaPedidos) {
            if (h.getNombreCliente().equalsIgnoreCase(nombre)) {
                resultado.add(h);
            }
        }
        return resultado;
    }

    /** Limpiar todos los pedidos */
    public void limpiarPedidos() {
        listaPedidos.clear();
        System.out.println("Lista de pedidos vaciada.");
    }

    // ─── ESTADO DEL SISTEMA ─────────────────────────────────

    public boolean isSistemaActivo() { return sistemaActivo; }

    public void activarSistema()  {
        sistemaActivo = true;
        System.out.println("Sistema activado.");
    }

    public void desactivarSistema() {
        sistemaActivo = false;
        System.out.println("Sistema desactivado.");
    }

    public List<Hamburguesa> getListaPedidos() { return listaPedidos; }

    // ─── UTIL ────────────────────────────────────────────────

    private boolean indiceValido(int indice) {
        if (indice < 0 || indice >= listaPedidos.size()) {
            System.out.println("Error: índice " + indice + " fuera de rango.");
            return false;
        }
        return true;
    }
}
