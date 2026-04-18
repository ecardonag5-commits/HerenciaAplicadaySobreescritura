package EmpleadoyGerente;

public class Gerente extends Empleado {
    private double bono;

    public Gerente(String nombre, double salario, double bono) {
        super(nombre, salario); // Llama al constructor del padre
        this.bono = bono;
    }

    @Override
    public double calcularSalario() {
        // Suma el salario base + bono
        return super.calcularSalario() + bono;
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Bono: " + bono);
    }
}
