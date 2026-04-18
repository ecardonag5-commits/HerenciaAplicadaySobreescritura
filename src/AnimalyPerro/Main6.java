package AnimalyPerro;

public class Main6 {
    public static void main(String[] args) {

        Animal a = new Animal();
        Perro p = new Perro();

        System.out.println("=== Animal ===");
        a.hacerSonido();

        System.out.println("\n=== Perro ===");
        p.hacerSonido();
    }
}
