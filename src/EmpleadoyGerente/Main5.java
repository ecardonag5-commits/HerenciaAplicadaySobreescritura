package EmpleadoyGerente;

	public class Main5 {
	    public static void main(String[] args) {

	        Empleado emp = new Empleado("Jose", 3000);
	        Gerente ger = new Gerente("yami", 4000, 1500);

	        System.out.println("=== Empleado ===");
	        emp.mostrar();

	        System.out.println("\n=== Gerente ===");
	        ger.mostrar();
	    }
	}


