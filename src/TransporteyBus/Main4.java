package TransporteyBus;

public class Main4 {
    public static void main(String[] args) {

        Transporte t = new Transporte(50);
        Bus bus = new Bus(40, "Centro - Universidad");

        System.out.println("=== Transporte ===");
        System.out.println(t.descripcion());

        System.out.println("\n=== Bus ===");
        System.out.println(bus.descripcion());
    }
}
