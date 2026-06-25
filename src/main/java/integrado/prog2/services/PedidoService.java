package integrado.prog2.services;

import integrado.prog2.entities.Pedido;
import integrado.prog2.entities.Producto;
import integrado.prog2.enums.Estado;
import integrado.prog2.enums.FormaPago;
import integrado.prog2.exception.EntidadNoEncontradaException;
import integrado.prog2.exception.ReglaNegocioException;
import java.util.ArrayList;
import java.util.List;

public class PedidoService {
    private final List<Pedido> pedidos = new ArrayList<>();
    private long ultimoIdPedido = 0;

    // Carga inicial y control transaccional del Pedido
    public Pedido iniciarPedido(Pedido provisional) throws ReglaNegocioException {
        if (provisional.getUsuario() == null) {
            throw new ReglaNegocioException("No se puede procesar una orden sin un cliente asociado."); // 
        }
        ultimoIdPedido++;
        provisional.setId(ultimoIdPedido);
        return provisional; // Retorna la instancia lista para recibir detalles
    }

    // Guarda de forma definitiva el pedido una vez validados los ítems
    public void registrarPedidoDefinitivo(Pedido pedidoCompleto) throws ReglaNegocioException {
        if (pedidoCompleto.getDetalles().isEmpty()) {
            throw new ReglaNegocioException("La orden debe contener al menos 1 renglón de detalle de comida."); // [cite: 379]
        }
        pedidos.add(pedidoCompleto); // Guarda de forma segura en la lista en memoria
    }

    public List<Pedido> listarPedidosActivos() {
        List<Pedido> activos = new ArrayList<>();
        for (Pedido p : pedidos) {
            if (!p.isEliminado()) activos.add(p);
        }
        return activos;
    }

    public Pedido buscarPedidoPorId(Long id) throws EntidadNoEncontradaException {
        for (Pedido p : pedidos) {
            if (p.getId().equals(id) && !p.isEliminado()) return p;
        }
        throw new EntidadNoEncontradaException("El Pedido N° " + id + " no fue localizado.");
    }

    public void actualizarEstadoYPago(Long id, Estado nuevoEstado, FormaPago nuevaForma) throws EntidadNoEncontradaException {
        Pedido p = buscarPedidoPorId(id);
        p.setEstado(nuevoEstado);
        p.setFormaPago(nuevaForma); // [cite: 387]
    }

    public void eliminarPedidoLogico(Long id) throws EntidadNoEncontradaException {
        Pedido p = buscarPedidoPorId(id);
        p.setEliminado(true); // Baja lógica estructural del pedido // [cite: 394]
    }
}