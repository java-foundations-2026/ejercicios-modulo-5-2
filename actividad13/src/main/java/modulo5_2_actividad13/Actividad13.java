package modulo5_2_actividad13;

public class Actividad13 {
  public static void main(String[] args) {
    boolean hasAccount = true;
    double cartTotal = 45.0;
    boolean shippingBlocked = false;
    // TODO: valida la compra.
    boolean compraValida = false;
    if (hasAccount && cartTotal > 0 && shippingBlocked == false) {
    	compraValida = true;
    }
    System.out.println("Compra permitida: " +compraValida);
  }
}
