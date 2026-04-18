package TransporteyBus;

public class Bus extends Transporte {//Bus hereda de transporte
    private String ruta;

    public Bus(int capacidad, String ruta) {
        super(capacidad); // Llama al constructor del padre
        this.ruta = ruta;
    }

    public String getRuta() {
		return ruta;
	}

	public void setRuta(String ruta) {
		this.ruta = ruta;
	}

	@Override
    public String descripcion() {
        // Reutiliza la descripción del padre y agrega más información
        return super.descripcion() + "\nRuta: " + ruta;
    }
}
