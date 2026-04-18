package ProductoyProductoPerecedero;

import java.time.LocalDate;

public class ProductoPerecedero extends Producto {
    private LocalDate fechaVencimiento;

    public ProductoPerecedero(String nombre, double precio, LocalDate fechaVencimiento) {
        super(nombre, precio); // Llamada al constructor padre
        this.fechaVencimiento = fechaVencimiento;
    }

    public boolean estaVencido() {
        LocalDate hoy = LocalDate.now();
        return hoy.isAfter(fechaVencimiento);
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Fecha de vencimiento: " + fechaVencimiento);

        if (estaVencido()) {
            System.out.println("⚠️ El producto está vencido");
        } else {
            System.out.println("✅ El producto está en buen estado");
        }
    }
}
