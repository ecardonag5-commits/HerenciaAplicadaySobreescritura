package ProductoyProductoPerecedero;

import java.time.LocalDate;
//ProductoPerecedero hereda de Producto.
//Super se usa para inicializar nombre y precio
//@Override se redefine mostrar() para agregar la fecha y el estado del producto

		public class Main3 {
		    public static void main(String[] args) {

		        Producto p1 = new Producto("Arroz", 10.50);
		        ProductoPerecedero p2 = new ProductoPerecedero(
		                "Leche", 
		                5.25, 
		                LocalDate.of(2026, 4, 17)
		        );

		        System.out.println("=== Producto normal ===");
		        p1.mostrar();

		        System.out.println("\n=== Producto perecedero ===");
		        p2.mostrar();
		    }
		
	}


