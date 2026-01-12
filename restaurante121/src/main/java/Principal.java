
public class Principal {

    public static void main(String[] args) {
        PilaProducto a = new PilaProducto();
        PilaProducto b = new PilaProducto();
        PilaProducto c = new PilaProducto();

        Producto p1 = new Producto("Hamburguesa", 35, 1);
        Producto p2 = new Producto("Salchipapa", 20, 3);
        Producto p3 = new Producto("Pollo", 40, 1);
        Producto p4 = new Producto("Pipocas de pollo", 15, 1);
        Producto p5 = new Producto("Milensa", 30, 1);
        Producto p6 = new Producto("Silpancho", 30, 1);
        a.adi(p1);
        a.adi(p2);
        b.adi(p3);
        b.adi(p4);
        c.adi(p5);
        c.adi(p6);
        //a.mostrar();
        ColaSimpleMenu men = new ColaSimpleMenu();
        Menu m1 = new Menu("Pollo", 40);
        Menu m2 = new Menu("Pipocas de pollo", 45);
        Menu m3 = new Menu("Hamburguesa", 35);
        Menu m4 = new Menu("Silpancho", 30);
        Menu m5 = new Menu("Salchipapa", 20);
        Menu m6 = new Menu("Milanesa", 30);
        men.adi(m1);
        men.adi(m2);
        men.adi(m3);
        men.adi(m4);
        men.adi(m5);
        men.adi(m6);
        System.out.println("------MENU------");
        men.mostrar();

        System.out.println();
        LS_NormalF lf1 = new LS_NormalF();
        lf1.adiFinal(new Factura("11/02/2023", "Juan", 798089, "QR", "11:07", a));
        lf1.adiFinal(new Factura("12/05/2023", "Evaristo Canaza", 12736858, "efectivo", "11:08", b));
        lf1.adiFinal(new Factura("13/03/2023", "Elias Choque", 102030, "QR", "17:30", c));
//		lf1.adiFinal(new Factura("14/04/2023", "Matias Sagarnaga", 14203449, "efectivo","11:08",a ));
//		lf1.adiFinal(new Factura("15/04/2023", "Evaristo Canaza", 12736858, "QR","17:30",a ));
//		lf1.adiFinal(new Factura("13/03/2023", "Hector Canaza", 12705060, "QR","13:30",a ));
        //	lf1.leer1(1);
        System.out.println("------FACTURAS------");
        lf1.mostrar();

        System.out.println();
        LD_NormalP lp1 = new LD_NormalP();
        lp1.adiFinal(new Producto("Pollo", 40, 1));
        lp1.adiFinal(new Producto("Pipocas de pollo ", 45, 1));
        lp1.adiFinal(new Producto("Hamburgues", 35, 1));
        lp1.adiFinal(new Producto("Silpancho", 30, 1));
        lp1.adiFinal(new Producto("Salchipapa", 20, 1));
        lp1.adiFinal(new Producto("Pipocas de pollo", 45, 1));
        lp1.adiFinal(new Producto("Salchipapa", 20, 1));
        lp1.adiFinal(new Producto("Silpancho", 30, 1));

        Restaurante r1 = new Restaurante(lf1, lp1);
        System.out.println("---------------------");
		ContarPedidos(lf1,"11/02/2023");
		System.out.println("---------------------");
		MontoTotalDeVentas(lf1,"11/02/2023");
		System.out.println("---------------------");
		ContarProductos(lf1,"11/02/2023");
		System.out.println("---------------------");
		CantidadDeConsumoCliente(lf1,"Juan");
		System.out.println("---------------------");
		MostrarLosPedidosFecha(lf1,"11/02/2023");
		System.out.println("---------------------");
		MostrarLasVentasPago(lf1,"QR");

    }

    static void MostrarLasVentasPago(LS_NormalF lf1, String pagox) {
        NodoF elem = lf1.getP();
        while (elem != null) {
            if (elem.getQ().getTipoPago().equals(pagox)) {
                elem.getQ().getPp().mostrar();

            }
            elem = elem.getSig();

        }

    }

    static void MostrarLosPedidosFecha(LS_NormalF lf1, String fechax) {
        NodoF elem = lf1.getP();
        while (elem != null) {
            if (elem.getQ().getFecha().equals(fechax)) {
                System.out.println(elem.getQ().getFecha());
                System.out.println(elem.getQ().getNomCliente());
                System.out.println(elem.getQ().getCiCliente());
                System.out.println(elem.getQ().getTipoPago());
                System.out.println(elem.getQ().getHora());

                elem.getQ().getPp().mostrar();
            }
            elem = elem.getSig();

        }

    }

    static void CantidadDeConsumoCliente(LS_NormalF lf1, String clientex) {
        NodoF elem = lf1.getP();
        int c = 0;
        while (elem != null) {
            if (elem.getQ().getNomCliente().equals(clientex)) {
                PilaProducto aux = new PilaProducto();
                PilaProducto x = elem.getQ().getPp();
                while (!x.esVacia()) {
                    Producto elem1 = x.eli();
                    c = c + elem1.getCantidad();
                    aux.adi(elem1);

                }
                x.vaciar(aux);

            }
            elem = elem.getSig();

        }
        System.out.println(c);

    }

    static void ContarProductos(LS_NormalF lf1, String fechax) {
        NodoF elem = lf1.getP();
        int c = 0;
        while (elem != null) {
            if (elem.getQ().getFecha().equals(fechax)) {
                PilaProducto aux = new PilaProducto();
                PilaProducto x = elem.getQ().getPp();
                while (!x.esVacia()) {
                    Producto elem1 = x.eli();
                    c++;
                    aux.adi(elem1);

                }
                x.vaciar(aux);

            }
            elem = elem.getSig();
        }
        System.out.println(c);

    }

    private static void MontoTotalDeVentas(LS_NormalF lf1, String fechax) {
        NodoF elem = lf1.getP();
        int s = 0;
        int pro = 1;
        while (elem != null) {
            if (elem.getQ().getFecha().equals(fechax)) {

                PilaProducto aux = new PilaProducto();
                PilaProducto x = elem.getQ().getPp();
                while (!x.esVacia()) {
                    Producto elem1 = x.eli();
                    s = s + elem1.getPrecio() * (pro * elem1.getCantidad());
                    aux.adi(elem1);

                }
                x.vaciar(aux);

            }
            elem = elem.getSig();

        }
        System.out.println(s);

    }

    static void ContarPedidos(LS_NormalF lf1, String fechax) {
        NodoF elem = lf1.getP();
        int c = 0;
        while (elem != null) {
            if (elem.getQ().getFecha().equals(fechax)) {
                PilaProducto aux = new PilaProducto();
                PilaProducto x = elem.getQ().getPp();
                while (!x.esVacia()) {
                    Producto elem1 = x.eli();
                    c++;
                    aux.adi(elem1);

                }
                x.vaciar(aux);
            }

            elem = elem.getSig();
        }
        System.out.println(c);

    }

}
