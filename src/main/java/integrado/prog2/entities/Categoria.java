package integrado.prog2.entities;

// 'extends Base' aplica el concepto de Herencia. Categoria adquiere id, eliminado y createdAt.
public class Categoria extends Base {
    private String nombre;
    private String descripcion;

    // Constructor vacío requerido por buenas prácticas
    public Categoria() { 
        super(); // Llama al constructor de Base para inicializar fecha y eliminado 
    }

    // Constructor completo para instanciar categorías rápidamente desde los servicios
    public Categoria(Long id, String nombre, String descripcion) {
        super();
        this.setId(id); // Asigna el ID heredado de la clase Base
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    // Sobrescritura del método toString(). 
    // La capa de UI (Consola) llamará a este método para listar la información limpiamente.
    @Override
    public String toString() {
        return "Categoría [ID: " + getId() + " | Nombre: " + nombre + " | Desc: " + descripcion + "]";
    }
}