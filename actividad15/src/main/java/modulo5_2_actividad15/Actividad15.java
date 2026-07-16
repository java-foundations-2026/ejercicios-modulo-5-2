package modulo5_2_actividad15;

public class Actividad15 {
  public static void main(String[] args) {
    String tvType = "color";
    int size = 14;
    double descuentoPulgadas = 0;
    double descuentoColor = 0;
    // TODO: calcula el descuento.
    if(tvType.equals("color")) {
    	descuentoColor = 0.2;
    	System.out.println("Las teles a color tienen descuento " + descuentoColor);
    	
    	if(size <=14 ) {
    		descuentoPulgadas = 8;
    		System.out.println("Las teles de 14 pulgadas tienen un descuento de " + descuentoPulgadas);
    	}else if(size<= 32) {
    		descuentoPulgadas = 15;
    		System.out.println("Las teles de 32 pulgadas tienen un descuento de" + descuentoPulgadas);
    	}
    }else {
    	System.out.println("Las teles en blanco y negro no tiene descuento " + descuentoColor);
    }
   }
  }
