package SistemadeFacturacionconHerencia;

public class Main10 {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Juan Pérez", "1234567-8");

        FacturaContado fc = new FacturaContado(1, cliente, 2000, 200);
        FacturaCredito fcr = new FacturaCredito(2, cliente, 6000, 800, 4);

        System.out.println("=== Factura Contado ===");
        fc.mostrarInfo();

        System.out.println("\n=== Factura Crédito ===");
        fcr.mostrarInfo();
        fcr.mostrarCuotas();
    }
}
//FacturaContado y FacturaCredito heredan de Factura.
//Encapsulamiento(Atributos privados en Cliente).
//@Override=cada tipo de factura calcula su total de forma distinta.
//Constructor=inicializa datos base, metodo total base

