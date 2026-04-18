package SistemadeFacturacionconHerencia;

public class FacturaCredito extends Factura {
    private double recargo;
    private int cuotas;

    public FacturaCredito(int numero, Cliente cliente, double total, double recargo, int cuotas) {
        super(numero, cliente, total);
        this.recargo = recargo;
        this.cuotas = cuotas;
    }

    @Override
    public double calcularTotal() {
        double totalFinal = super.calcularTotal() + recargo;

        return Math.max(totalFinal, 0);
    }

    public void mostrarCuotas() {
        double cuota = calcularTotal() / cuotas;
        System.out.println("Pago en " + cuotas + " cuotas de: " + cuota);
    }
}