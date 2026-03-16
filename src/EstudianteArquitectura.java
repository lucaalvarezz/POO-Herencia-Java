// Clase derivada que hereda de la clase Estudiante.
// Representa a un estudiante de la carrera de Arquitectura.
// Cada subclase puede tener atributos y comportamientos propios.

public class EstudianteArquitectura extends Estudiante {

    // Atributo propio de la subclase
    private String softwareFavorito;

    // Constructor que reutiliza el constructor de la clase base
    public EstudianteArquitectura(String nombre, String matricula, String carrera, double promedio, String softwareFavorito) {
        super(nombre, matricula, carrera, promedio);
        this.softwareFavorito = softwareFavorito;
    }

    // Sobrescritura del metodo mostrarDatos()
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Software favorito: " + softwareFavorito);
    }
}