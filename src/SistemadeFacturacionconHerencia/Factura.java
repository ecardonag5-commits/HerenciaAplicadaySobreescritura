package SistemadeFacturacionconHerencia;

public class Factura {
    protected int numero;
    protected Cliente cliente;
    protected double total;

    public Factura(int numero, Cliente cliente, double total) {
        this.numero = numero;
        this.cliente = cliente;
        setTotal(total); // Validación
    }

    public double calcularTotal() {
        return total;
    }

    // Encapsulamiento con validación
    public void setTotal(double total) {
        if (total < 0) {
            this.total = 0;
            System.out.println("El total no puede ser negativo. Se asignó 0.");
        } else {
            this.total = total;
        }
    }

    public double getTotal() {
        return total;
    }

    public void mostrarInfo() {
        System.out.println("Factura No: " + numero);
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("NIT: " + cliente.getNit());
        System.out.println("Total: " + calcularTotal());
    }
}