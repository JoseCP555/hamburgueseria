public class Hamburguesa {

    // Atributos privados
    private String tipo;
    private String nombreCliente;
    private boolean queso;
    private boolean tocineta;
    private String tamaño;
    private double precio;

    // Constructor completo
    public Hamburguesa(String tipo, String nombreCliente, boolean queso, boolean tocineta, String tamaño) {
        this.tipo = tipo;
        this.nombreCliente = nombreCliente;
        this.queso = queso;
        this.tocineta = tocineta;
        this.tamaño = tamaño;
        this.precio = calcularPrecio();
    }

    // Constructor vacío
    public Hamburguesa() {
        this.tipo = "";
        this.nombreCliente = "";
        this.queso = false;
        this.tocineta = false;
        this.tamaño = "Pequeño";
        this.precio = 0.0;
    }

    // Getters
    public String getTipo() { return tipo; }
    public String getNombreCliente() { return nombreCliente; }
    public boolean isQueso() { return queso; }
    public boolean isTocineta() { return tocineta; }
    public String getTamaño() { return tamaño; }
    public double getPrecio() { return precio; }

    // Setters
    public void setTipo(String tipo) {
        this.tipo = tipo;
        this.precio = calcularPrecio();
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public void setQueso(boolean queso) {
        this.queso = queso;
        this.precio = calcularPrecio();
    }

    public void setTocineta(boolean tocineta) {
        this.tocineta = tocineta;
        this.precio = calcularPrecio();
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
        this.precio = calcularPrecio();
    }

    // Calcular precio según tipo, tamaño y extras
    public double calcularPrecio() {
        double base = 0.0;

        switch (tipo) {
            case "Clásica":      base = 8000; break;
            case "Doble Carne":  base = 12000; break;
            case "Pollo":        base = 10000; break;
            case "BBQ":          base = 11000; break;
            case "Vegetariana":  base = 9000;  break;
            default:             base = 8000;
        }

        switch (tamaño) {
            case "Pequeño": break;
            case "Mediano":  base += 2000; break;
            case "Grande":   base += 4000; break;
        }

        if (queso)    base += 1500;
        if (tocineta) base += 2000;

        return base;
    }

    @Override
    public String toString() {
        return String.format(
            "Cliente: %s | Tipo: %s | Tamaño: %s | Queso: %s | Tocineta: %s | Precio: $%.0f",
            nombreCliente, tipo, tamaño,
            queso ? "Sí" : "No",
            tocineta ? "Sí" : "No",
            precio
        );
    }
}
