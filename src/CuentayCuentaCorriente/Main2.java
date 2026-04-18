package CuentayCuentaCorriente;

public class Main2 {
    public static void main(String[] args) {

        Cuenta cuenta = new Cuenta(1000);
        CuentaCorriente cc = new CuentaCorriente(1000, 500);

        System.out.println("=== Cuenta normal ===");
        cuenta.retirar(1200); // No permite
        cuenta.mostrarSaldo();

        System.out.println("\n=== Cuenta corriente ===");
        cc.retirar(1200); // Sí permite (usa sobregiro)
        cc.mostrarSaldo();

        cc.retirar(500); // Excede límite
        cc.mostrarSaldo();
    }
}
