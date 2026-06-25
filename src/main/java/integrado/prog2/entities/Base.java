package integrado.prog2.entities;

import java.time.LocalDateTime;

// 'abstract' impide que se creen instancias directas de esta clase.
// Funciona como la base obligatoria del diseño del sistema según el UML.
public abstract class Base {
    
    // Atributos encapsulados (private) comunes para todo el sistema
    private Long id;                  // Identificador único autogenerado en memoria
    private boolean eliminado;       // Bandera para aplicar la baja lógica (Soft Delete)
    private LocalDateTime createdAt; // Fecha y hora exacta de registro automático 

    // Constructor por defecto: se ejecuta cada vez que creamos un Usuario, Producto, etc.
    public Base() {
        this.eliminado = false;      // Todo objeto inicia activo (no eliminado) 
        this.createdAt = LocalDateTime.now(); // Captura el momento exacto en el reloj del sistema 
    }

    // --- MÉTODOS GETTERS Y SETTERS (Encapsulamiento obligatorio)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public boolean isEliminado() { return eliminado; }
    public void setEliminado(boolean eliminado) { this.eliminado = eliminado; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}