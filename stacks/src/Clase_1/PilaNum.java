package Clase_1;

/** Array-based stack of integers. */
public class PilaNum extends Vector {
	// Ponemos los atributos y los encapsulamos
	private int tope;

	// Creamos el constructor
	PilaNum() {
		// el constructor pone valores por defecto a
		// los atributos cuando creamos un objeto
		tope = -1;
	}

	// Para ver si la pila actualmente esta vacia
	// Creamos una funcion booleana

	boolean esVacia() {
		return tope == -1;
	}

	boolean esLlena() {
		return tope == (max - 1);
	}

	void adicionar(int x) {
		// Si la pila esta llena no adicionamos
		if (esLlena()) {
			System.out.println("Pila llena");
		} else {
			// Si no esta llena recorremos el tope y
			// adicionamos
			tope = tope + 1;
			v[tope] = x;
		}
	}

	// Funcion que devuelve el ultimo elemento
	// Returns -1 when the stack is empty
	int eliminar() {
		int x = -1;
		if (esVacia()) {
			System.out.println("Pila vacia");
		} else {
			x = v[tope];
			tope = tope - 1;
		}
		return x;
	}

	// Si queremos adicionar n elementos
	void llenar(int n) {
		for (int i = 0; i < n; i++) {
			int x = Leer.datoInt();
			adicionar(x);
		}
	}

	// Si quiero traspasar TODOD el contenido
	// de una pila a otra...
	// Moving the elements reverses their order
	void vaciar(PilaNum Z) {
		while (!Z.esVacia()) {
			int x = Z.eliminar();
			adicionar(x);
		}
	}

	// Elements must be popped to be read, so an auxiliary stack restores them
	void mostrar() {
		if (esVacia()) {
			System.out.println("Pila vacia");
		} else {
			System.out.println("Datos de la Pila:");
			PilaNum auxPila = new PilaNum();
			while (!esVacia()) {
				int x = eliminar();
				System.out.println(x);
				auxPila.adicionar(x);
			}
			vaciar(auxPila);
		}
	}

	// Funcion para retornar el nro de elementos
	int nroElem() {
		return tope + 1;
	}

	public int getTope() {
		return tope;
	}

	public void setTope(int tope) {
		this.tope = tope;
	}

}
