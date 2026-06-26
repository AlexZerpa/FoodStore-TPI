# Food Store - Sistema de Gestión de Pedidos de Comida

Este proyecto es el Trabajo Práctico Integrador para la materia **Programación 2** de la **Tecnicatura Universitaria en Programación (UTN)**. 
Consiste en una aplicación de consola modularizada que simula la gestión CRUD completa de un negocio de comidas utilizando colecciones en memoria.

---

## 🎥 Video Demostrativo y Entrega
* 🔗 **Enlace al Video Explicativo (YouTube/Drive Público):** https://www.youtube.com/watch?v=tt9RXAgLCXs
* 📄 **Documentación Académica (Informe PDF):** https://drive.google.com/file/d/1mhmKguXPbBbwWOxHCsMRVuiIVJ6M3seB/view?usp=sharing
* 

---

## 🚀 Requisitos de Ejecución
* **Lenguaje:** Java 21 (JDK 21)
* **Gestor de Dependencias:** Maven
* **IDE Recomendado:** NetBeans 17 o superior / IntelliJ IDEA

---

## 🛠️ Instrucciones para Compilar y Ejecutar

### Opción 1: Desde NetBeans (Recomendado)
1. Abre NetBeans.
2. Ve a `File > Open Project` y selecciona la carpeta raíz de este repositorio (`FoodStore`).
3. Haz clic derecho sobre el nombre del proyecto y selecciona **Clean and Build** para descargar las dependencias y compilar con Java 21.
4. Haz clic en el botón verde de **Run Project** (o presiona `F6`) para iniciar la interfaz de consola en la pestaña *Output*.

### Opción 2: Desde la Terminal
Si tienes Maven configurado en tu sistema, ejecuta en la raíz:
```bash
mvn clean package
java -jar target/FoodStore-1.0-SNAPSHOT.jar
