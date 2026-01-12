import java.util.Scanner;

public class Menu {
	private String comida;
	private int precio;
	public Menu(String comida, int precio) {
		
		this.comida = comida;
		this.precio = precio;
	}
	public Menu() {
		this.comida="";
		this.precio=0;
		
	}
	
	public String getComida() {
		return comida;
	}
	public void setComida(String comida) {
		this.comida = comida;
	}
	public int getPrecio() {
		return precio;
	}
	public void setPrecio(int precio) {
		this.precio = precio;
	}
	public void mostrar() {
		System.out.println("\tcomida:"+this.comida);
		System.out.println("\tprecio:"+this.precio);
		
	}
	public void leer() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Intro comida-precio");
		this.comida=sc.next();
		this.precio=sc.nextInt();
	
		
		
	}


}
