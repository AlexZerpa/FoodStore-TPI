package integrado.prog2.exception;

// Heredar de Exception obliga a que sea una excepción de tipo "Checked"
// Esto significa que el compilador nos exigirá usar bloques try-catch al invocarla.
public class EntidadNoEncontradaException extends Exception {
    
    // Constructor que recibe un mensaje personalizado explicando qué no se encontró
    public EntidadNoEncontradaException(String mensaje) {
        super(mensaje); // Pasa el mensaje a la clase padre Exception
    }
}