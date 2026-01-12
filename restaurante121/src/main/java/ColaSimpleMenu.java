import java.util.Scanner;

public class ColaSimpleMenu extends ColaMenu {
	public ColaSimpleMenu() {
		super();
	}
	public boolean esVacia() {
		if(fr == fi)
			return true;
		return false;
		
	}
	public boolean esLlena() {
		if(fi == max-1)
			return true;
		return false;
	}
	public void adi(Menu elem) {
		if(esLlena())
			System.out.println("cola simple llena!!!");
		else {
			fi++;
			v[fi] = elem;
		}
	}
	public Menu eli() {
		Menu elem = new Menu("",0);
		if(esVacia())
			System.out.println("Cola simple vacia!!");
		else {
			fr++;
			elem = v[fr];
		}
		return elem;
	}
	public int nroElem() {
		return (fi - fr);
	}
	public void vaciar(ColaSimpleMenu z) {
		while(!z.esVacia()) {
			adi(z.eli());
		}
	}
	public void llenar(int n) {
		Scanner lee = new Scanner(System.in);
		
		for (int i = 1; i <= n; i++) {
			System.out.println("Intr. comida,precio");
			String  comida = lee.next();
	
			int  precio = lee.nextInt();
			
			Menu x = new Menu(comida,precio);
			adi(x);
		}
	}
	public void mostrar() {
		ColaSimpleMenu aux = new ColaSimpleMenu();
		Menu x;
		while(!esVacia()) {
			x = eli();
			x.mostrar();
			aux.adi(x);
		}
		vaciar(aux);
	}
	public void adi(String string, String string2, int i) {
		// TODO Auto-generated method stub
		
	}
	
	

}
