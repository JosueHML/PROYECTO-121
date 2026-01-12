import java.util.Scanner;

public class Producto {
	private String nombre;
	private int precio;
	private int cantidad;
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getPrecio() {
		return precio;
	}
	public void setPrecio(int precio) {
		this.precio = precio;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	public Producto(String nombre, int precio,int cantidad) {
		
		this.nombre = nombre;
		this.precio = precio;
		this.cantidad = cantidad;
	}
	public Producto() {
		this.nombre = "";
		this.precio = 0;
		this.cantidad=0;
		
		
	}
	 public void leer() {
	    	Scanner sc=new Scanner(System.in);
			System.out.println("Intro nombre-precio-cantidad");
			this.nombre=sc.next();
			this.precio=sc.nextInt();
			this.cantidad=sc.nextInt();
			
	    	
	    }
	    public void mostrar() {
	    	System.out.println("\tnombre:"+this.nombre);
			System.out.println("\tprecio:"+this.precio);
			System.out.println("\tcantidad:"+this.cantidad);
	    	System.out.println();
	    }
	    public void leermenu() {
	    	Scanner sc=new Scanner(System.in);
			System.out.println("Intro nombre-precio");
			this.nombre=sc.next();
			this.precio=sc.nextInt();
			
	    	
	    }
	    public void mostrarmenu() {
	    	System.out.println("\tnombre:"+this.nombre);
			System.out.println("\tprecio:"+this.precio);
			
	    	System.out.println();
	    	
	    }
	

}
