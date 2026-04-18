package VehiculoyMoto;

public class Main7 {
    public static void main(String[] args) {

        Vehiculo v = new Vehiculo("Toyota", 120);
        Moto m = new Moto("Yamaha", 180, 250);

        System.out.println("=== Vehículo ===");
        v.mostrarInfo();

        System.out.println("\n=== Moto ===");
        m.mostrarInfo();
    }
}
