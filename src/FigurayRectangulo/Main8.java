package FigurayRectangulo;

public class Main8 {
    public static void main(String[] args) {

        Figura rect = new Rectangulo(5, 3);
        Figura circ = new Circulo(4);

        System.out.println("Área del rectángulo: " + rect.calcularArea());
        System.out.println("Área del círculo: " + circ.calcularArea());
    }
}
