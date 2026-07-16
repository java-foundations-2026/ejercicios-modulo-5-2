package modulo5_2_actividad13;

public class Actividad13 {
  public static void main(String[] args) {
    boolean hasAccount = true;
    double cartTotal = 45.0;
    boolean shippingBlocked = false;
     // TODO: valida la compra.
    if(hasAccount  && cartTotal == 45) {
    	System.out.println("Compra permitida: " + !shippingBlocked);
    }else {
    	 System.out.println("Compra permitida: " + shippingBlocked);
    }
  }
}
