package modulo5_2_actividad15;

public class Actividad15 {
  public static void main(String[] args) {
    String tvType = "color";
    int size = 14;
    int discount;
    
    // TODO: calcula el descuento.
    
    if (tvType.equals("color")) {
        if (size >= 14) {
            discount = 8;
        } else {
            discount = 5;
        }
    } else {
        if (size >= 14) {
            discount = 6;
        } else {
            discount = 3;
        }
    }

    System.out.println("Descuento: " + discount);
    
  }
}
