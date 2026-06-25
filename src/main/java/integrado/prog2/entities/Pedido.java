package integrado.prog2.entities;

import integrado.prog2.enums.Estado;
import integrado.prog2.enums.FormaPago;
import integrado.prog2.interfaces.Calculable; // Implementación de la interfaz obligatoria
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Usamos 'implements Calculable' para cumplir el contrato del diseño
public class Pedido extends Base implements Calculable {
    private LocalDate fecha;
    private Estado estado;
    private Double total;
    private FormaPago formaPago;
    private Usuario usuario; // El cliente que realizó la orden
    
    // Colección interna que guarda las líneas de ítems agregados (Composición 1..N) 
    private List<DetallePedido> detalles; 

    public Pedido() {
        super();
        this.fecha = LocalDate.now();         // Captura el día de la compra automáticamente 
        this.estado = Estado.PENDIENTE;       // Todo pedido arranca en estado inicial pendiente
        this.total = 0.0;
        this.detalles = new ArrayList<>();   // Inicialización de la estructura de datos dinámica 
    }

    public Pedido(Long id, Usuario usuario, FormaPago formaPago) {
        this(); // Invoca primero al constructor sin parámetros para inicializar listas y fechas
        this.setId(id);
        this.usuario = usuario;
        this.formaPago = formaPago;
    }

    // --- MÉTODOS SOLICITADOS EXPLÍCITAMENTE EN EL UML ---

    // Agrega una línea de producto al pedido y actualiza el total inmediatamente 
    public void addDetallePedido(int cantidad, Double subtotal, Producto producto) {
        // El ID del detalle se calcula dinámicamente según el tamaño actual de la lista
        Long nuevoIdDetalle = (long) (detalles.size() + 1);
        DetallePedido nuevoDetalle = new DetallePedido(nuevoIdDetalle, cantidad, producto);
        detalles.add(nuevoDetalle);
        
        calcularTotal(); // Llamada obligatoria para mantener la consistencia del dinero
    }

    // Busca si un producto ya se encuentra cargado en el carrito de compras del pedido
    public DetallePedido findeDetallePedidoByProducto(Producto producto) {
        for (DetallePedido dp : detalles) {
            if (dp.getProducto().getId().equals(producto.getId())) {
                return dp; // Retorna la coincidencia encontrada
            }
        }
        return null; // Si no estaba en el pedido, retorna nulo
    }

    // Quita un producto específico de las líneas de detalle del pedido
    public void deleteDetallePedidoByProducto(Producto producto) {
        DetallePedido dp = findeDetallePedidoByProducto(producto);
        if (dp != null) {
            detalles.remove(dp); // Lo remueve físicamente de este pedido
            calcularTotal();     // Recalcula la sumatoria total del dinero
        }
    }

    // Cumplimiento del contrato de la Interfaz Calculable
    @Override
    public void calcularTotal() {
        double acumulador = 0.0;
        for (DetallePedido dp : detalles) {
            acumulador += dp.getSubtotal(); // Suma el valor económico de cada renglón
        }
        this.total = acumulador; // Asigna el valor final calculado
    }

    // Getters y Setters
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public Estado getEstado() { return estado; }
    public void setEstado(Estado estado) { this.estado = estado; }
    public Double getTotal() { return total; }
    public FormaPago getFormaPago() { return formaPago; }
    public void setFormaPago(FormaPago formaPago) { this.formaPago = formaPago; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public List<DetallePedido> getDetalles() { return detalles; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=========================================\n");
        sb.append("Pedido ID: ").append(getId()).append(" | Fecha: ").append(fecha).append("\n");
        sb.append("Cliente: ").append(usuario.getNombre()).append(" ").append(usuario.getApellido()).append("\n");
        sb.append("Estado: ").append(estado).append(" | Medio de Pago: ").append(formaPago).append("\n");
        sb.append("----------------- DETALLE -----------------\n");
        for (DetallePedido dp : detalles) {
            sb.append(dp.toString()).append("\n");
        }
        sb.append("-------------------------------------------\n");
        sb.append("MONTO TOTAL FACTURADO: $").append(total).append("\n");
        sb.append("=========================================");
        return sb.toString();
    }
}