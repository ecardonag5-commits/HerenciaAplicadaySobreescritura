package LibroyLibroDigital;

public class Main9 {
    public static void main(String[] args) {

        Libro libro = new Libro("Cien Años de Soledad", "Gabriel García Márquez");
        LibroDigital ebook = new LibroDigital("Java Básico", "Juan Pérez", 2.5);

        System.out.println("=== Libro ===");
        libro.mostrarInfo();

        System.out.println("\n=== Libro Digital ===");
        ebook.mostrarInfo();
    }
}
