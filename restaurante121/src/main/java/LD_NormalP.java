import java.util.Scanner;



public class LD_NormalP extends ListaNormalP{
	public LD_NormalP() {
		super();
	}

	public boolean esVacia() {
		if (P == null) {
			return true;
		}
		return false;
	}

	public int nroNodos() {
		int c = 0;
		NodoP R = P;
		while (R != null) {
			c++;
			R = R.getSig();
		}
		return c;
	}

	public void adiPrimero(Producto x) {
		NodoP nuevo = new NodoP();
		if (esVacia()) {
			P = nuevo;
		} else {
			nuevo.setSig(P);
			nuevo.setProd(x);
			P.setAnt(nuevo);
			
			P = nuevo;
		}
	}

	public void adiFinal(Producto x) {
		NodoP nuevo = new NodoP();
		nuevo.setProd(x);
		if (esVacia()) {
			P = nuevo;
		} else {
			NodoP R = P;
			while (R.getSig() != null) {
				R = R.getSig();
			}
			R.setSig(nuevo);
			nuevo.setAnt(R);
		}
	}

	public NodoP eliPrimero() {
		NodoP x = new NodoP();
		if (!esVacia()) {
			if (nroNodos() == 1) {
				x = P;
				P = null;
			} else {
				x = P;
				P = P.getSig();
				P.setAnt(null);
				x.setSig(null);
			}
		}
		return x;
	}

	public NodoP eliFInal() {
		NodoP x = new NodoP();
		if (!esVacia()) {
			if (nroNodos() == 1) {
				x = P;
				P = null;
			} else {
				NodoP R = P;
				while (R.getSig() != null) {
					R = R.getSig();
				}
				x = R;
				NodoP aux = R.getAnt();
				aux.setSig(null);
				x.setAnt(null);
			}
		}
		return x;
	}

	public void mostrar() {
		NodoP R = P;
		while (R != null) {
			R.getProd().mostrar();
			R = R.getSig();
		}
	}

	/*public void leer1(int n) {
		String nom;
		int edad;
		for (int i = 1; i <= n; i++) {
			Scanner lee = new Scanner(System.in);
			System.out.print("Ingrese el nombre: ");
			nom = lee.nextLine();
			System.out.print("Ingrese la edad: ");
			edad = lee.nextInt();
			adiPrimero(nom,edad);
		}
	}

	public void leer2(int n) {
		String nom;
		int edad;
		for (int i = 1; i <= n; i++) {
			Scanner lee = new Scanner(System.in);
			System.out.print("Ingrese el nombre: ");
			nom = lee.nextLine();
			System.out.print("Ingrese la edad: ");
			edad = lee.nextInt();
			adiFinal(nom, edad);
		}
	}*/


}
