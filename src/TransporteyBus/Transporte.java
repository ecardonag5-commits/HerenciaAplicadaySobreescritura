package TransporteyBus;

public class Transporte {
	protected int capacidad;

	public Transporte(int capacidad) {

		this.capacidad = capacidad;
	}
	
	
	public int getCapacidad() {
		return capacidad;
	}


	public void setCapacidad(int capacidad) {
		this.capacidad = capacidad;
	}


	public String descripcion() {
		return "Capacidad:" + capacidad + "pasajeros";
	}
	
}
