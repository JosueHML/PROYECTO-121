
public class Restaurante {
	private LS_NormalF lsf;
	private LD_NormalP menu;
	
	public Restaurante(LS_NormalF lsf, LD_NormalP menu) {
		
		this.lsf = lsf;
		this.menu = menu;
	}
	public Restaurante() {
		this.lsf=null;
		this.menu=null;
		
		
	}
	public LS_NormalF getLsf() {
		return lsf;
	}
	public void setLsf(LS_NormalF lsf) {
		this.lsf = lsf;
	}
	public LD_NormalP getMenu() {
		return menu;
	}
	public void setMenu(LD_NormalP menu) {
		this.menu = menu;
	}
	public void mostrar() {
		System.out.println("\nFacturas---------------");
		lsf.mostrar();
		System.out.println("\nMenus---------------");
		menu.mostrar();	
	}
	
	
	
}
