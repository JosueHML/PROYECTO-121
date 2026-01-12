import java.util.Scanner;

public class Factura {
	private String fecha;
	private String nomCliente;
	private int ciCliente;
	private String tipoPago;
	private String hora;
	private PilaProducto pp;
	
	
	
	public Factura(String fecha, String nomCliente, int ciCliente, String tipoPago, String hora,PilaProducto pp) {
		
		this.fecha = fecha;
		this.nomCliente = nomCliente;
		this.ciCliente = ciCliente;
		this.tipoPago = tipoPago;
		this.hora=hora;
		this.pp = pp;
	}
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	public String getNomCliente() {
		return nomCliente;
	}
	public void setNomCliente(String nomCliente) {
		this.nomCliente = nomCliente;
	}
	public int getCiCliente() {
		return ciCliente;
	}
	public void setCiCliente(int ciCliente) {
		this.ciCliente = ciCliente;
	}
	public String getTipoPago() {
		return tipoPago;
	}
	public void setTipoPago(String tipoPago) {
		this.tipoPago = tipoPago;
	}
	public PilaProducto getPp() {
		return pp;
	}
	public void setPp(PilaProducto pp) {
		this.pp = pp;
	}
	public String getHora() {
		return hora;
	}
	public void setHora(String hora) {
		this.hora = hora;
	}
	public void leer() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Intro fecha-nomcliente-ciCliente-tipoPago-hora-pp");
		this.fecha=sc.next();
		this.nomCliente=sc.next();
		this.ciCliente=sc.nextInt();
		this.tipoPago=sc.next();
		this.hora=sc.next();
		this.pp.llenar(1);
		
		
	}
	public void mostrar() {
		System.out.println("fecha:"+this.fecha);
		System.out.println("nomCliente:"+this.nomCliente);
		System.out.println("ciCliente:"+this.ciCliente);
		System.out.println("tipoPago:"+this.tipoPago);
		System.out.println("hora:"+this.hora);
		System.out.println("Pila");
		pp.mostrar();
		
	}
	

}
