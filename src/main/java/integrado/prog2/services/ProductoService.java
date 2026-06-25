package integrado.prog2.services;

import integrado.prog2.entities.Categoria;
import integrado.prog2.entities.Producto;
import integrado.prog2.exception.EntidadNoEncontradaException;
import integrado.prog2.exception.ReglaNegocioException;
import java.util.ArrayList;
import java.util.List;

/**
 * Servicio encargado de gestionar la lógica de negocio para Categorías y Productos.
 * Almacena la información temporalmente en colecciones en memoria (List).
 */
public class ProductoService {
    // Almacenamiento en memoria para simular una base de datos
    private final List<Categoria> categorias = new ArrayList<>();
    private final List<Producto> productos = new ArrayList<>();
    
    // Autoincrementales para asignar IDs únicos a las entidades
    private long ultimoIdCategoria = 0;
    private long ultimoIdProducto = 0;

    // ==========================================
    // SECCIÓN CRUD: CATEGORÍAS
    // ==========================================
    
    /**
     * Crea una nueva categoría validando que el nombre no esté vacío y no se repita.
     * Parametro cat Objeto Categoria con los datos a registrar.
     * @return La categoría creada con su ID asignado.
     * @throws ReglaNegocioException Si el nombre está vacío o ya existe una categoría activa idéntica.
     */
    public Categoria crearCategoria(Categoria cat) throws ReglaNegocioException {
        // Validación: Nombre obligatorio y sin espacios en blanco vacíos
        if (cat.getNombre() == null || cat.getNombre().trim().isEmpty()) {
            throw new ReglaNegocioException("El nombre de la categoría no puede estar vacío."); 
        }
        // Validación: Evitar duplicados ignorando mayúsculas/minúsculas entre categorías activas
        for (Categoria c : categorias) {
            if (!c.isEliminado() && c.getNombre().equalsIgnoreCase(cat.getNombre())) {
                throw new ReglaNegocioException("Ya existe una categoría con el nombre: " + cat.getNombre()); 
            }
        }
        // Incremento del secuenciador y asignación de ID único
        ultimoIdCategoria++;
        cat.setId(ultimoIdCategoria);
        categorias.add(cat);
        return cat;
    }

    /**
     * Recupera todas las categorías que no han sido dadas de baja de manera lógica.
     * * @return Lista de categorías activas.
     */
    public List<Categoria> listarCategoriasActivas() {
        List<Categoria> activas = new ArrayList<>();
        for (Categoria c : categorias) {
            if (!c.isEliminado()) activas.add(c); // Filtra las que eliminadas de forma lógica
        }
        return activas;
    }

    /**
     * Busca una categoría activa por su ID.
     * * @param id Identificador de la categoría.
     * @return El objeto Categoria si es encontrado y está activo.
     * @throws EntidadNoEncontradaException Si el ID no existe o la categoría fue dada de baja.
     */
    public Categoria buscarCategoriaPorId(Long id) throws EntidadNoEncontradaException {
        for (Categoria c : categorias) {
            if (c.getId().equals(id) && !c.isEliminado()) return c;
        }
        throw new EntidadNoEncontradaException("Categoría ID " + id + " no existe."); 
    }

    /**
     * Modifica el nombre y la descripción de una categoría existente.
     * * @param id Identificador de la categoría a editar.
     * @param nombre Nuevo nombre para la categoría.
     * @param desc Nueva descripción para la categoría.
     * @throws EntidadNoEncontradaException Si la categoría no existe.
     * @throws ReglaNegocioException Si el nuevo nombre es nulo o vacío.
     */
    public void editarCategoria(Long id, String nombre, String desc) throws EntidadNoEncontradaException, ReglaNegocioException {
        Categoria c = buscarCategoriaPorId(id); // Si no la encuentra, lanza EntidadNoEncontradaException
        if (nombre == null || nombre.trim().isEmpty()) throw new ReglaNegocioException("Nombre inválido.");
        
        c.setNombre(nombre);
        c.setDescripcion(desc);
    }

    /**
     * Realiza una baja lógica (Soft Delete) de la categoría cambiando su estado de eliminación.
     * El registro se mantiene en la lista pero ya no será visible en las búsquedas o listados comunes.
     * * @param id Identificador de la categoría a eliminar.
     * @throws EntidadNoEncontradaException Si la categoría no existe.
     */
    public void eliminarCategoriaLogico(Long id) throws EntidadNoEncontradaException {
        Categoria c = buscarCategoriaPorId(id);
        c.setEliminado(true); // Se marca como borrado lógico sin removerlo de la colección 'categorias'
    }

    // ==========================================
    // SECCIÓN CRUD: PRODUCTOS
    // ==========================================
    
    /**
     * Registra un nuevo producto en el catálogo previa validación de sus campos obligatorios.
     * * @param prod Objeto Producto a registrar.
     * @return El producto guardado con su ID asignado.
     * @throws ReglaNegocioException Si los valores de precio/stock son negativos o si el nombre falta.
     */
    public Producto crearProducto(Producto prod) throws ReglaNegocioException {
        // Reglas de negocio obligatorias básicas
        if (prod.getPrecio() < 0) throw new ReglaNegocioException("El precio del producto no puede ser inferior a 0.");  
        if (prod.getStock() < 0) throw new ReglaNegocioException("El stock inicial no puede ser inferior a 0."); 
        if (prod.getNombre() == null || prod.getNombre().trim().isEmpty()) throw new ReglaNegocioException("El nombre es requerido."); 
        
        // Asignación de ID y almacenamiento
        ultimoIdProducto++;
        prod.setId(ultimoIdProducto);
        productos.add(prod);
        return prod;
    }

    /**
     * Filtra y retorna únicamente los productos del catálogo que no se encuentran eliminados.
     * * @return Lista de productos activos.
     */
    public List<Producto> listarProductosActivos() {
        List<Producto> activos = new ArrayList<>();
        for (Producto p : productos) {
            if (!p.isEliminado()) activos.add(p);
        }
        return activos;
    }

    /**
     * Busca un producto activo a partir de su ID único.
     * * @param id Identificador del producto.
     * @return El objeto Producto si está activo y coincide con el ID.
     * @throws EntidadNoEncontradaException Si el producto no se encuentra en la lista o está eliminado.
     */
    public Producto buscarProductoPorId(Long id) throws EntidadNoEncontradaException {
        for (Producto p : productos) {
            if (p.getId().equals(id) && !p.isEliminado()) return p;
        }
        throw new EntidadNoEncontradaException("Producto con ID " + id + " no existe en el catálogo."); 
    }

    /**
     * Actualiza la información completa de un producto existente con los datos provistos.
     * * @param id Identificador del producto a modificar.
     * @param nuevosDatos Objeto Producto contenedor de los nuevos valores.
     * @throws EntidadNoEncontradaException Si el producto original no existe.
     * @throws ReglaNegocioException Si los nuevos valores de stock o precio violan las restricciones.
     */
    public void editarProducto(Long id, Producto nuevosDatos) throws EntidadNoEncontradaException, ReglaNegocioException {
        Producto p = buscarProductoPorId(id); // Valida existencia
        
        // Validación de coherencia comercial
        if (nuevosDatos.getPrecio() < 0 || nuevosDatos.getStock() < 0) {
            throw new ReglaNegocioException("Precio o stock inválidos (deben ser mayores o iguales a 0)."); 
        }
        
        // Reemplazo de atributos
        p.setNombre(nuevosDatos.getNombre());
        p.setPrecio(nuevosDatos.getPrecio());
        p.setStock(nuevosDatos.getStock());
        p.setDescripcion(nuevosDatos.getDescripcion());
        p.setDisponible(nuevosDatos.getDisponible());
        p.setCategoria(nuevosDatos.getCategoria());
    }

    /**
     * Aplica una baja lógica (Soft Delete) al producto indicado mediante su ID.
     * * @param id Identificador del producto a eliminar.
     * @throws EntidadNoEncontradaException Si el producto no es hallado en la colección.
     */
    public void eliminarProductoLogico(Long id) throws EntidadNoEncontradaException {
        Producto p = buscarProductoPorId(id);
        p.setEliminado(true); // Cambia el flag para simular el borrado sin alterar el array
    }
}