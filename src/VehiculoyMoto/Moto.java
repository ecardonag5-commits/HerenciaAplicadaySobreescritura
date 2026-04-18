package VehiculoyMoto;

public class Moto extends Vehiculo {
    private int cilindrada;

    public Moto(String marca, double velocidad, int cilindrada) {
        super(marca, velocidad); // Llama al constructor del padre
        this.cilindrada = cilindrada;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo(); // Reutiliza la info del vehículo
        System.out.println("Cilindrada: " + cilindrada + " cc");
    }
}
