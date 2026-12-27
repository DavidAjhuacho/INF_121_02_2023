package Clase_2_ej1;

/** Array-based stack of Practica objects. */
public class PilaP extends Vector {
	// Ponemos los atributos y los encapsulamos
	private int tope;

	// Creamos el constructor
	PilaP() {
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

	void adicionar(Practica x) {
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
	// Returns a blank object when empty, so callers never get null
	Practica eliminar() {
		Practica x=new Practica();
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
			Practica x=new Practica();
			x.leer();
			adicionar(x);
		}
	}

	// Si quiero traspasar TODOD el contenido
	// de una pila a otra...
	// Moving the elements reverses their order
	void vaciar(PilaP Z) {
		while (!Z.esVacia()) {
			Practica x = Z.eliminar();
			adicionar(x);
		}
	}

	// Elements must be popped to be read, so an auxiliary stack restores them
	void mostrar() {
		if (esVacia()) {
			System.out.println("Pila vacia");
		} else {
			System.out.println("Datos de la Pila:");
			PilaP auxPila = new PilaP();
			while (!esVacia()) {
				Practica x = eliminar();
				x.mostrar();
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
