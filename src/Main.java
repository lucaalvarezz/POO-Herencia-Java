// Clase principal donde se crean los objetos de las clases derivadas.
// Aquí se prueba el funcionamiento de la herencia.

public class Main {

    public static void main(String[] args) {

        // Crear objeto de la clase derivada EstudianteIngenieria
        EstudianteIngenieria e1 = new EstudianteIngenieria(
                "Luis", "A12345", "Ingenieria", 9.3, "Software"
        );

        // Crear objeto de la clase derivada EstudianteArquitectura
        EstudianteArquitectura e2 = new EstudianteArquitectura(
                "Ana", "A54321", "Arquitectura", 8.7, "AutoCAD"
        );

        // Mostrar información de los estudiantes
        e1.mostrarDatos();

        System.out.println("--------------------");

        e2.mostrarDatos();
    }
}