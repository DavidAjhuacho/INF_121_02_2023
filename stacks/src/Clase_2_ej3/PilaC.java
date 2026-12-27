package Clase_2_ej3;


/** Array-based stack of Caja objects. */
public class PilaC extends Vector {
	// Ponemos los atributos y los encapsulamos
	private int tope;

	// Creamos el constructor
	PilaC() {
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

	void adicionar(Caja x) {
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
	Caja eliminar() {
		Caja x=new Caja();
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
			Caja x=new Caja();
			x.leer();
			adicionar(x);
		}
	}

	// Si quiero traspasar TODOD el contenido
	// de una pila a otra...
	// Moving the elements reverses their order
	void vaciar(PilaC Z) {
		while (!Z.esVacia()) {
			Caja x = Z.eliminar();
			adicionar(x);
		}
	}

	// Elements must be popped to be read, so an auxiliary stack restores them
	void mostrar() {
		if (esVacia()) {
			System.out.println("Pila vacia");
		} else {
			System.out.println("Datos de la Pila:");
			PilaC auxPila = new PilaC();
			while (!esVacia()) {
				Caja x = eliminar();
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
