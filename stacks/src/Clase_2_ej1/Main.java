package Clase_2_ej1;

/** Exercises with a stack of practices. */
public class Main {
//Inciso a) Mostrar todas las practicas con nota de aprobaci´on (nota ≥ 51).
	// All practices are saved so A stays the same
	static void mostrarPra(PilaP A) {
		PilaP auxPila = new PilaP();
		while (!A.esVacia()) {
			Practica x = A.eliminar();
			if (x.getNota() >= 51) {
				x.mostrar();
			}
			auxPila.adicionar(x);
		}
		A.vaciar(auxPila);
	}

//Inciso b) Verificar
	// Checks if a student has a practice; the loop never stops early so A can be restored
	static boolean verif(PilaP A, String X) {
		PilaP auxPila = new PilaP();
		int existe = 0;
		while (!A.esVacia()) {
			Practica x = A.eliminar();
			if (x.getNombre().equals(X)) {
				existe = 1;
			}
			auxPila.adicionar(x);
		}
		A.vaciar(auxPila);
		return existe == 1;
	}

	// Inciso c)
	// Average grade of practice k; returns -1 when there are none
	static double calcProm(PilaP A, int k) {
		int contador = 0;
		double suma = 0;
		PilaP auxPila = new PilaP();
		while (!A.esVacia()) {
			Practica x = A.eliminar();
			if (x.getNroPractica() == k) {
				suma = suma + x.getNota();
				contador++;
			}
			auxPila.adicionar(x);
		}
		A.vaciar(auxPila);
		if (contador == 0) {
			System.out.println("Error no existe");
			return -1;
		} else {
			return suma / contador;
		}
	}

	public static void main(String[] args) {
		PilaP A = new PilaP();
		int n = Leer.datoInt();
		A.llenar(n);
		A.mostrar();
		// Inciso a)
		mostrarPra(A);
		// Inciso b)
		String name = Leer.dato();
		if (verif(A, name)) {
			System.out.println("Existe alguna practica de " + name);
		} else {
			System.out.println("No existe");
		}
		// Inciso c)
		int k = Leer.datoInt();
		double resp = calcProm(A, k);
		if (resp == -1) {
			System.out.println("Error!");
		} else {
			System.out.println("El promedio es: " + resp);
		}
	}
}
