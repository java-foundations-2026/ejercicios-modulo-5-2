package modulo5_2_actividad13;

public class Actividad13 {
  public static void main(String[] args) {
    boolean hasAccount = true;
    double cartTotal = 45.0;
    boolean shippingBlocked = false;
    // TODO: valida la compra.
    
    if (!hasAccount) {
    	System.out.println("Creese una cuenta o inicie sesion antes de comprar.");
    }else if(shippingBlocked) {
    	System.out.println("No se permite envios a esa dirección disculpe.");
    }else if(cartTotal <=0 ) {
    	System.out.println("Error de compra, el carrito esta vacio.");
    }else {
    	System.out.println("Gracias por su compra :)");
    }
  }
}
