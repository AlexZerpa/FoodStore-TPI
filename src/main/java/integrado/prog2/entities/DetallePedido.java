package integrado.prog2.entities;

public class DetallePedido extends Base {
    private int cantidad;
    private Double subtotal;
    private Producto producto; // Relación de asociación N:1 con el Producto comprado

    public DetallePedido() { super(); }

    // Al construir el detalle, calculamos el subtotal multiplicando la cantidad por el precio unitario del Producto.
    public DetallePedido(Long id, int cantidad, Producto producto) {
        super();
        this.setId(id);
        this.cantidad = cantidad;
        this.producto = producto;
        this.subtotal = cantidad * producto.getPrecio(); // Lógica directa requerida
    }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public Double getSubtotal() { return subtotal; }
    public void setSubtotal(Double subtotal) { this.subtotal = subtotal; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    @Override
    public String toString() {
        return "    • " + producto.getNombre() + " | Cantidad: " + cantidad + " | Renglón Subtotal: $" + subtotal;
    }
}