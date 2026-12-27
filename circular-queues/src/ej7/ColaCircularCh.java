package ej7;

/** Circular array-based queue of characters. */
public class ColaCircularCh extends ColaCh {

	ColaCircularCh() {
	}

	// Que metodos/funciones tiene una cola circular?

	// Para ver el nroElementos
	// Adding max avoids a negative result when fi has wrapped around
	int nroElem() {
		return ((fi - fr) + max) % max;
	}

	// Para ver si esta vacia la CC
	boolean esVacia() {
		return nroElem() == 0;
	}

	// One slot stays free, otherwise full and empty would look the same
	boolean esLlena() {
		return nroElem() == max - 1;
	}

	// The modulo returns to the start of the array to reuse freed slots
	void adicionar(char x) {
		if (!esLlena()) {
			fi = (fi + 1) % max;
			v[fi] = x;
		} else {
			System.out.println("Cola circular llena!");
		}
	}

	// fr also wraps around; returns a blank space when empty
	char eliminar() {
		char x = ' ';
		if (!esVacia()) {
			fr = (fr + 1) % max;
			x = v[fr];
		} else {
			System.out.println("Cola circular vacia!");
		}
		return x;
	}

	void llenar(int n) {
		for (int i = 0; i < n; i++) {
			String x = Leer.dato();
			adicionar(x.charAt(0));
		}
	}

	// Moves everything from Z to this queue, keeping the order
	void vaciar(ColaCircularCh Z) {
		while (!Z.esVacia()) {
			adicionar(Z.eliminar());
		}
	}

	// Elements must be removed to be read, so an auxiliary queue restores them
	void mostrar() {
		if (esVacia()) {
			System.out.println("Cola circular vacia");
		} else {
			ColaCircularCh aux = new ColaCircularCh();
			System.out.println("Datos de la cola circular:");
			while (!esVacia()) {
				char x = eliminar();
				System.out.println(x);
				aux.adicionar(x);
			}
			vaciar(aux);
		}

	}

}
