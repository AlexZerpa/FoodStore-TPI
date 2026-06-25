package integrado.prog2.ui;

import integrado.prog2.entities.*;
import integrado.prog2.enums.*;
import integrado.prog2.exception.*;
import integrado.prog2.services.*;

import java.util.Scanner;

public class MenuUI {
    private final UsuarioService usuarioService = new UsuarioService();
    private final ProductoService productoService = new ProductoService();
    private final PedidoService pedidoService = new PedidoService();
    private final Scanner scanner = new Scanner(System.in);

    public void iniciar() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n=== SISTEMA DE PEDIDOS (FOOD STORE) ===");
            System.out.println("1. Categorías");
            System.out.println("2. Productos");
            System.out.println("3. Usuarios");
            System.out.println("4. Pedidos");
            System.out.println("0. Salir");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> menuCategorias();
                case 2 -> menuProductos();
                case 3 -> menuUsuarios();
                case 4 -> menuPedidos();
                case 0 -> System.out.println("¡Gracias por utilizar Food Store!");
                default -> System.out.println("Opción inválida. Intente nuevamente.");
            }
        }
    }

    private void menuCategorias() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n--- GESTIÓN DE CATEGORÍAS ---");
            System.out.println("1. Listar categorías");
            System.out.println("2. Crear categoría");
            System.out.println("3. Editar categoría");
            System.out.println("4. Eliminar categoría");
            System.out.println("0. Volver al menú principal");
            opcion = leerEntero("Seleccione: ");

            try {
                switch (opcion) {
                    case 1 -> { 
                        var lista = productoService.listarCategoriasActivas();
                        if (lista.isEmpty()) System.out.println("No hay categorías cargadas.");
                        else lista.forEach(System.out::println);
                    }
                    case 2 -> { 
                        String nombre = leerTexto("Nombre de la categoría: ");
                        String desc = leerTexto("Descripción: ");
                        Categoria nueva = productoService.crearCategoria(new Categoria(0L, nombre, desc));
                        System.out.println("Categoría creada con éxito. ID generado: " + nueva.getId());
                    }
                    case 3 -> { 
                        Long id = (long) leerEntero("Ingrese ID de la categoría a editar: ");
                        String nombre = leerTexto("Nuevo nombre: ");
                        String desc = leerTexto("Nueva descripción: ");
                        productoService.editarCategoria(id, nombre, desc);
                        System.out.println("Categoría modificada con éxito.");
                    }
                    case 4 -> { 
                        Long id = (long) leerEntero("Ingrese ID de la categoría a eliminar: ");
                        String conf = leerTexto("¿Confirmar eliminación lógica? (S/N): ");
                        if (conf.equalsIgnoreCase("S")) {
                            productoService.eliminarCategoriaLogico(id);
                            System.out.println("Categoría dada de baja.");
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void menuProductos() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n--- GESTIÓN DE PRODUCTOS ---");
            System.out.println("1. Listar productos");
            System.out.println("2. Crear producto");
            System.out.println("3. Editar producto");
            System.out.println("4. Eliminar producto");
            System.out.println("0. Volver");
            opcion = leerEntero("Seleccione: ");

            try {
                switch (opcion) {
                    case 1 -> { 
                        var lista = productoService.listarProductosActivos();
                        if (lista.isEmpty()) System.out.println("No hay productos en el catálogo.");
                        else lista.forEach(System.out::println);
                    }
                    case 2 -> { 
                        String nombre = leerTexto("Nombre del producto: ");
                        double precio = leerDouble("Precio: ");
                        int stock = leerEntero("Stock inicial: ");
                        String desc = leerTexto("Descripción: ");
                        
                        System.out.println("Categorías disponibles:");
                        productoService.listarCategoriasActivas().forEach(System.out::println);
                        Long idCat = (long) leerEntero("Ingrese el ID de la categoría para asociar: ");
                        Categoria cat = productoService.buscarCategoriaPorId(idCat);

                        Producto nuevo = new Producto(0L, nombre, precio, desc, stock, "imagen.png", true, cat);
                        productoService.crearProducto(nuevo);
                        System.out.println("Producto añadido al catálogo con ID: " + nuevo.getId());
                    }
                    case 3 -> { 
                        Long id = (long) leerEntero("Ingrese ID del producto a modificar: ");
                        Producto existente = productoService.buscarProductoPorId(id);
                        
                        String nombre = leerTexto("Nuevo nombre (" + existente.getNombre() + "): ");
                        double precio = leerDouble("Nuevo precio ($" + existente.getPrecio() + "): ");
                        int stock = leerEntero("Nuevo stock (" + existente.getStock() + "): ");
                        
                        Producto actualizados = new Producto(id, nombre, precio, existente.getDescripcion(), stock, existente.getImagen(), true, existente.getCategoria());
                        productoService.editarProducto(id, actualizados);
                        System.out.println("Producto modificado correctamente.");
                    }
                    case 4 -> { 
                        Long id = (long) leerEntero("Ingrese ID del producto a dar de baja: ");
                        String conf = leerTexto("¿Eliminar? (S/N): ");
                        if (conf.equalsIgnoreCase("S")) {
                            productoService.eliminarProductoLogico(id);
                            System.out.println("Producto deshabilitado con éxito.");
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Error operativo: " + e.getMessage());
            }
        }
    }

    private void menuUsuarios() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n--- GESTIÓN DE USUARIOS ---");
            System.out.println("1. Listar usuarios");
            System.out.println("2. Crear usuario");
            System.out.println("3. Editar usuario");
            System.out.println("4. Eliminar usuario");
            System.out.println("0. Volver");
            opcion = leerEntero("Seleccione: ");

            try {
                switch (opcion) {
                    case 1 -> { 
                        var lista = usuarioService.listarActivos();
                        if (lista.isEmpty()) System.out.println("No hay usuarios registrados.");
                        else lista.forEach(System.out::println);
                    }
                    case 2 -> { 
                        String nombre = leerTexto("Nombre: ");
                        String apellido = leerTexto("Apellido: ");
                        String mail = leerTexto("Email (único): ");
                        String cel = leerTexto("Celular: ");
                        String pass = leerTexto("Contraseña: ");
                        
                        Usuario nuevo = new Usuario(0L, nombre, apellido, mail, cel, pass, Rol.USUARIO);
                        usuarioService.crear(nuevo);
                        System.out.println("Usuario guardado con ID: " + nuevo.getId());
                    }
                    case 3 -> { 
                        Long id = (long) leerEntero("Ingrese ID del usuario a modificar: ");
                        Usuario u = usuarioService.buscarPorId(id);
                        
                        String nombre = leerTexto("Nuevo nombre (" + u.getNombre() + "): ");
                        String apellido = leerTexto("Nuevo apellido (" + u.getApellido() + "): ");
                        String mail = leerTexto("Nuevo mail (" + u.getMail() + "): ");
                        
                        Usuario act = new Usuario(id, nombre, apellido, mail, u.getCelular(), u.getContraseña(), u.getRol());
                        usuarioService.editar(id, act);
                        System.out.println("Usuario modificado.");
                    }
                    case 4 -> { 
                        Long id = (long) leerEntero("Ingrese ID del usuario a dar de baja: ");
                        String conf = leerTexto("¿Eliminar? (S/N): ");
                        if (conf.equalsIgnoreCase("S")) {
                            usuarioService.eliminarLogico(id);
                            System.out.println("Usuario inactivado.");
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Error operativo: " + e.getMessage());
            }
        }
    }

    private void menuPedidos() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n--- GESTIÓN DE PEDIDOS ---");
            System.out.println("1. Listar pedidos");
            System.out.println("2. Crear nuevo pedido (con detalles)");
            System.out.println("3. Actualizar estado / forma de pago");
            System.out.println("4. Cancelar / Eliminar pedido");
            System.out.println("0. Volver");
            opcion = leerEntero("Seleccione: ");

            try {
                switch (opcion) {
                    case 1 -> { 
                        var lista = pedidoService.listarPedidosActivos();
                        if (lista.isEmpty()) System.out.println("No hay transacciones registradas.");
                        else lista.forEach(System.out::println);
                    }
                    case 2 -> { 
                        System.out.println("Usuarios activos en el sistema:");
                        usuarioService.listarActivos().forEach(System.out::println);
                        Long idUsr = (long) leerEntero("Seleccione el ID del cliente: ");
                        Usuario cliente = usuarioService.buscarPorId(idUsr);

                        Pedido provisional = new Pedido(0L, cliente, FormaPago.EFECTIVO);
                        pedidoService.iniciarPedido(provisional);

                        boolean agregando = true;
                        while (agregando) {
                            System.out.println("\nCatálogo disponible para añadir al pedido:");
                            productoService.listarProductosActivos().forEach(System.out::println);
                            Long idProd = (long) leerEntero("Ingrese el ID del Producto: ");
                            Producto prod = productoService.buscarProductoPorId(idProd);

                            int cant = leerEntero("Cantidad: ");
                            if (cant <= 0) throw new ReglaNegocioException("La cantidad debe ser mayor a 0.");
                            if (cant > prod.getStock()) throw new ReglaNegocioException("Stock insuficiente en cocina.");

                            provisional.addDetallePedido(cant, cant * prod.getPrecio(), prod);
                            prod.setStock(prod.getStock() - cant);

                            String mas = leerTexto("¿Desea agregar otro producto a la orden? (S/N): ");
                            if (!mas.equalsIgnoreCase("S")) agregando = false;
                        }

                        pedidoService.registrarPedidoDefinitivo(provisional);
                        System.out.println("\n" + provisional);
                        System.out.println("Pedido registrado con éxito. ID: " + provisional.getId());
                    }
                    case 3 -> { 
                        Long id = (long) leerEntero("Ingrese el ID del Pedido a modificar: ");
                        Pedido p = pedidoService.buscarPedidoPorId(id);

                        System.out.println("Estados: 1.PENDIENTE, 2.CONFIRMADO, 3.TERMINADO, 4.CANCELADO");
                        int estOpt = leerEntero("Seleccione el nuevo estado (Número): ");
                        Estado nuevoEst = switch (estOpt) {
                            case 2 -> Estado.CONFIRMADO;
                            case 3 -> Estado.TERMINADO;
                            case 4 -> Estado.CANCELADO;
                            default -> Estado.PENDIENTE;
                        };

                        System.out.println("Métodos de Pago: 1.TARJETA, 2.TRANSFERENCIA, 3.EFECTIVO");
                        int pagOpt = leerEntero("Seleccione método (Número): ");
                        FormaPago nuevoPago = switch (pagOpt) {
                            case 1 -> FormaPago.TARJETA;
                            case 2 -> FormaPago.TRANSFERENCIA;
                            default -> FormaPago.EFECTIVO;
                        };

                        pedidoService.actualizarEstadoYPago(id, nuevoEst, nuevoPago);
                        System.out.println("Parámetros del pedido actualizados.");
                    }
                    case 4 -> { 
                        Long id = (long) leerEntero("Ingrese ID del Pedido a eliminar: ");
                        String conf = leerTexto("¿Seguro que desea eliminar este pedido? (S/N): ");
                        if (conf.equalsIgnoreCase("S")) {
                            pedidoService.eliminarPedidoLogico(id);
                            System.out.println("Pedido eliminado del registro activo.");
                        }
                    }
                }
            } catch (Exception e) {
                System.out.println("Transacción Cancelada: " + e.getMessage());
            }
        }
    }

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número entero válido.");
            }
        }
    }

    private double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un valor numérico decimal.");
            }
        }
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }
}