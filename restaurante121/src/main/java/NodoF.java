
public class NodoF {
	private Factura q;  //define el dato objeto Factura
	private NodoF sig; //definiendo el campo enlace sig
	
	public NodoF() {  //constructor
		sig = null;
	}

	public Factura getQ() {
		return q;
	}

	public void setQ(Factura q) {
		this.q = q;
	}

	public NodoF getSig() {
		return sig;
	}

	public void setSig(NodoF sig) {
		this.sig = sig;
	}

}
