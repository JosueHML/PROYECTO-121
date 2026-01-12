
public class NodoP {
	private Producto prod;  //define el dato objeto Factura
	private NodoP sig;
	private NodoP ant;
	public NodoP() {  //constructor
		sig = null;
		ant = null;
	}
	public Producto getProd() {
		return prod;
	}
	public void setProd(Producto prod) {
		this.prod = prod;
	}
	public NodoP getSig() {
		return sig;
	}
	public void setSig(NodoP sig) {
		this.sig = sig;
	}
	public NodoP getAnt() {
		return ant;
	}
	public void setAnt(NodoP ant) {
		this.ant = ant;
	}
	
}
