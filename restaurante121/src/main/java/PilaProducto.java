import java.util.Scanner;



public class PilaProducto extends VectorP{
	private int  tope;
    PilaProducto(){
    	this.tope=-1;
    	
    }
    public boolean esVacia() {
		if(this.tope == -1)
			return true;
		return false;
	}
	public boolean esLlena() {
		if(this.tope == this.max-1)
			return true;
		return false;
	}
	
	public void adi( Producto elem) {
		if(this.esLlena())
			System.out.println("Pila llena!!!");
		else {
			this.tope++;
			this.v[this.tope] = elem;
		}
	}
	
	public Producto eli() {
		Producto elem = new Producto();   
		if(this.esVacia())
			System.out.println("Pila Vacia!!");
		else {
			elem = this.v[this.tope];
			this.tope--;
		}
		return elem;
	}
	
	public void llenar(int n) {
		Scanner lee = new Scanner(System.in);
		for (int i = 0; i < n; i++) {
			
			System.out.println("int. nombre-precio-cantidad");
			String nombre=lee.next();
			int precio=lee.nextInt();
			int cantidad=lee.nextInt();
			Producto e = new Producto(nombre,precio,cantidad);
			this.adi(e);
		}
	}
	
	public void mostrar() {
		PilaProducto aux = new PilaProducto();
		while(!esVacia()) {
			
			Producto elem = this.eli();
			
			elem.mostrar();
			aux.adi(elem);
		}
		this.vaciar(aux);
	}
	public void vaciar(PilaProducto aux) {
		while(!aux.esVacia()) {
			this.adi(aux.eli());
		}
	}
	public int nroElem() {
		return tope+1;
	}

}
