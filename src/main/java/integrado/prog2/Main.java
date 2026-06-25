package integrado.prog2;

import integrado.prog2.ui.MenuUI;

public class Main {

    public static void main(String[] args) {
        // Instanciamos el controlador de la interfaz de usuario por consola
        MenuUI menu = new MenuUI();
        
        // Iniciamos la ejecución estable del flujo general
        menu.iniciar();
    }
}
