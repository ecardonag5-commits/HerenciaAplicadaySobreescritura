package LibroyLibroDigital;

public class LibroDigital extends Libro {
    private double tamanoMB;

    public LibroDigital(String titulo, String autor, double tamanoMB) {
        super(titulo, autor); // Llama al constructor del padre
        this.tamanoMB = tamanoMB;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // Reutiliza la info del libro
        System.out.println("Tamaño: " + tamanoMB + " MB");
    }
}
