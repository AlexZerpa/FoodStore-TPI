package integrado.prog2.entities;

import integrado.prog2.enums.Rol; // Importamos el enum para utilizar tipos de datos fuertemente tipados

public class Usuario extends Base {
    private String nombre;
    private String apellido;
    private String mail; // Recuerda: Las pautas piden validar que este campo sea único.
    private String celular;
    private String contraseña;
    private Rol rol; // Atributo cuyo valor solo puede ser ADMIN o USUARIO

    public Usuario() { super(); }

    public Usuario(Long id, String nombre, String apellido, String mail, String celular, String contraseña, Rol rol) {
        super();
        this.setId(id);
        this.nombre = nombre;
        this.apellido = apellido;
        this.mail = mail;
        this.celular = celular;
        this.contraseña = contraseña;
        this.rol = rol;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public String getMail() { return mail; }
    public void setMail(String mail) { this.mail = mail; }
    public String getCelular() { return celular; }
    public void setCelular(String celular) { this.celular = celular; }
    public String getContraseña() { return contraseña; }
    public void setContraseña(String contraseña) { this.contraseña = contraseña; }
    public Rol getRol() { return rol; }
    public void setRol(Rol rol) { this.rol = rol; }

    @Override
    public String toString() {
        return "Usuario [ID: " + getId() + " | Nombre completo: " + nombre + " " + apellido + " | Correo: " + mail + " | Rol: " + rol + "]";
    }
}