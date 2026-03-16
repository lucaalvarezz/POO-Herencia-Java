// Clase derivada que hereda de la clase Estudiante.
// Representa a un estudiante de la carrera de Ingeniería.
// Demuestra el uso de herencia en Programación Orientada a Objetos.

public class EstudianteIngenieria extends Estudiante {

    // Atributo propio de la subclase
    private String especialidad;

    // Constructor que llama al constructor de la clase base usando super()
    public EstudianteIngenieria(String nombre, String matricula, String carrera, double promedio, String especialidad) {
        super(nombre, matricula, carrera, promedio);
        this.especialidad = especialidad;
    }

    // Sobrescritura del metodo mostrarDatos()
    // Primero muestra los datos de la clase base y luego los propios
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Especialidad: " + especialidad);
    }
}