package PersonaDocenteEstudiante;

public class Docente extends Persona { //para agregar los datos de nombre y edad se solicito herencia de la clase persona.
	private String especialidad;

	public Docente(String nombre, int edad, String especialidad) {
		super(nombre, edad); // llama al constructor de Persona
		this.especialidad = especialidad;
	}

	public String getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(String especialidad) {
		this.especialidad = especialidad;
	}

	@Override
	public void mostrar() {
		super.mostrar(); // reutiliza el metodo de Persona
		System.out.println("Especialidad: "+ especialidad);
	}
	
	
}
