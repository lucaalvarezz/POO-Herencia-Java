// Clase base que representa a un estudiante.
// Contiene los atributos y métodos comunes que serán heredados por otras clases.

public class Estudiante {

    // Atributos de la clase
    protected String nombre;
    protected String matricula;
    protected String carrera;
    protected double promedio;

    // Constructor para inicializar los datos del estudiante
    public Estudiante(String nombre, String matricula, String carrera, double promedio) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.carrera = carrera;
        this.promedio = promedio;
    }

    // Metodo para mostrar los datos del estudiante
    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Matricula: " + matricula);
        System.out.println("Carrera: " + carrera);
        System.out.println("Promedio: " + promedio);
    }
}