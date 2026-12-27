package EjemploColaCircular;

/** Example of a circular queue of integers. */
public class Main {

	public static void main(String[] args) {
		ColaCircularN A=new ColaCircularN();
		int n=Leer.datoInt();
		A.llenar(n);
		A.mostrar();
		A.eliminar();
		A.eliminar();
		A.eliminar();
		A.mostrar();
		
	}

}
