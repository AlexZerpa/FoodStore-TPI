package integrado.prog2.entities;

public class Producto extends Base {
    private String nombre;
    private Double precio;
    private String descripcion;
    private int stock;
    private String imagen;
    private Boolean disponible;
    
    // Relación de Asociación (Muchos Productos pertenecen a una Categoría) 
    private Categoria categoria; 

    public Producto() { super(); }

    public Producto(Long id, String nombre, Double precio, String descripcion, int stock, String imagen, Boolean disponible, Categoria categoria) {
        super();
        this.setId(id);
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.stock = stock;
        this.imagen = imagen;
        this.disponible = disponible;
        this.categoria = categoria;
    }

    // Getters y Setters para lectura y escritura controlada
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getImagen() { return imagen; }
    public void setImagen(String imagen) { this.imagen = imagen; }
    public Boolean getDisponible() { return disponible; }
    public void setDisponible(Boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        // Validación en línea (operador ternario) para evitar que rompa si el producto no tiene categoría asociada
        String nombreCat = (categoria != null) ? categoria.getNombre() : "Sin Categoría";
        return "Producto [ID: " + getId() + " | Nombre: " + nombre + " | Precio: $" + precio + " | Stock: " + stock + " | Cat: " + nombreCat + "]";
    }
}