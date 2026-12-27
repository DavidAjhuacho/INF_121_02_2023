package ej7;

/** Exercises with a circular queue of characters. */
public class Main {

	// Inciso a)
	// Checks if X can be read from any starting point, by rotating the queue once per round
	static boolean verif(ColaCircularCh A, String X) {
		int existe = 0;
		int n = A.nroElem();
		for (int i = 0; i < n; i++) {
			// Con el orden actual vemos si podemos formar una cadena
			String cadenaAuxiliar = "";
			for (int j = 0; j < n; j++) {
				char c = A.eliminar();
				A.adicionar(c);
				cadenaAuxiliar += c;
				if (cadenaAuxiliar.equals(X)) {
					existe = 1;
				}
			}
			char che = A.eliminar();
			A.adicionar(che);
		}
		return existe == 1;
	}

	// Inciso b) mover los mas repetidos al principio
	// First finds the highest count, then moves every letter that reaches it
	static void moverPrin(ColaCircularCh A) {
		int maximaCantidad = 0;
		for (char ch = 'A'; ch <= 'Z'; ch++) {
			// Para cada caracter veo cuantas veces existe
			int n = A.nroElem();
			int cnt = 0;
			for (int i = 0; i < n; i++) {
				char x = A.eliminar();
				if (x == ch) {
					cnt++;
				}
				A.adicionar(x);
			}
			if (cnt > maximaCantidad) {
				maximaCantidad = cnt;
			}
		}
		// Vamos a ver que letras tienen esa cantidad de repeticiones
		ColaCircularCh principio = new ColaCircularCh();
		for (char ch = 'A'; ch <= 'Z'; ch++) {
			// Para cada caracter veo cuantas veces existe
			int n = A.nroElem();
			int cnt = 0;
			for (int i = 0; i < n; i++) {
				char x = A.eliminar();
				if (x == ch) {
					cnt++;
				}
				A.adicionar(x);
			}
			if (cnt == maximaCantidad) {
				// movemos a las letras con el valor ch al principio
				for (int i = 0; i < n; i++) {
					char x = A.eliminar();
					if (x == ch) {
						principio.adicionar(x);
					} else {
						A.adicionar(x);
					}
				}
			}
		}
		principio.vaciar(A);
		A.vaciar(principio);
	}

	// Inciso c)
	// Eliminar repetidos y conservar solo uno
	// Keeps the first copy of each character and drops the later ones
	static void eliRep(ColaCircularCh A) {
		ColaCircularCh aux = new ColaCircularCh();
		ColaCircularCh sinRep = new ColaCircularCh();
		while (!A.esVacia()) {
			char x = A.eliminar();
			// Quiero ver quienes despues de x son diferentes
			while (!A.esVacia()) {
				char y = A.eliminar();
				if (x != y) {
					aux.adicionar(y);
				}
			}
			sinRep.adicionar(x);
			A.vaciar(aux);
		}
		A.vaciar(sinRep);
	}

	// Inciso d)
	// Each round takes the front element and puts it back one place earlier than the previous one
	static void invertir(ColaCircularCh A) {
		int n = A.nroElem() - 1;// en n iteraciones la cola estara invertida
		int rango = n;
		for (int i = 1; i <= n; i++) {
			char x = A.eliminar();
			for (int j = 1; j <= n; j++) {
				char y = A.eliminar();
				A.adicionar(y);
				if (j == rango) {
					A.adicionar(x);
					rango--;
				}
			}
		}
	}

	public static void main(String[] args) {
		ColaCircularCh A = new ColaCircularCh();
		int n = Leer.datoInt();
		A.llenar(n);
		A.mostrar();

		// Inciso a)
		if (verif(A, "DIA")) {
			System.out.println("Existe!");
		} else {
			System.out.println("No existe pe!");
		}
		// Inciso b)
		// moverPrin(A);
		// A.mostrar();
		// Inciso c)
		// eliRep(A);
		// A.mostrar();

		// Inciso d)
		// invertir(A);
		// A.mostrar();

	}

}
