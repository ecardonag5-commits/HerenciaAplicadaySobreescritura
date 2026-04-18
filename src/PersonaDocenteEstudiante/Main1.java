package PersonaDocenteEstudiante;

import java.time.LocalDate;
public class Main1 {

	public static void main(String[] args) {
		Persona persona = new Persona ("Esau", 28);
		Docente docente = new Docente ("Walter", 38,"Programacion");
		Estudiante estudiante = new Estudiante ("Victor", 20, "0905-25-400");
		
		System.out.println("===Persona===");
		persona.mostrar();
		
		System.out.println("\n====Docente====");
		docente.mostrar();
		
		System.out.println("\n===Estudiante===");
		estudiante.mostrar();

	}
	

}
